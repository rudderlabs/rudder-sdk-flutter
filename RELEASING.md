# Release the Flutter SDK

This repository uses Melos and GitHub Actions.

## Release controls

Get approval before these actions:

- Start the **Draft new release** workflow.
- Merge the release pull request into `main`.
- Publish a package manually.
- Merge the back-merge pull request into `develop`.
- Change a release-related Linear ticket status or send a manual Slack message.

Use a merge commit for both release pull requests. Do not use squash or rebase.

## Required access

Confirm these GitHub settings:

- GitHub App client ID in the `RELEASE_APP_ID` repository variable
- `RELEASE_PRIVATE_KEY` repository or organization secret
- `SLACK_BOT_TOKEN` repository or organization secret
- `SLACK_RELEASE_CHANNEL_ID` repository or organization secret

Confirm that each public package has a pub.dev trusted publisher.

The expected package settings are in
[`.github/pubdev-trusted-publishers.json`](.github/pubdev-trusted-publishers.json).

See the [pub.dev trusted-publishing guide](https://dart.dev/tools/pub/automated-publishing) for the pub.dev setup.

The release sanity uses the release GitHub App to start `flutter-release-sanity.yaml` in
`rudderlabs/rudder-mobile-sdk-test`. The app needs Actions write access to that repository.

## Prepare a release

1. Merge all required changes into `develop`.
2. Confirm that all required checks pass.
3. Confirm that each customer change uses a versionable Conventional Commit type.
4. Use `feat:` for a minor version increase.
5. Use `fix:` for a patch version increase.
6. Do not use `chore:` for a customer change.
7. Confirm that each required native Android or iOS version is public.
8. Create the Linear release ticket.
9. Create or select the release coordination message in `#sdk-dev`.
10. Copy the message URL for the release workflow.

Melos uses these versionable types: `feat`, `fix`, `bug`, `perf`, `refactor`, `revert`, and `docs`.

Check the commits for each package that must ship:

```bash
git fetch origin develop --tags
git log PACKAGE_TAG..origin/develop --pretty=format:'%s' -- PACKAGE_PATH
```

Replace `PACKAGE_TAG` with the last package tag. Replace `PACKAGE_PATH` with the package directory.

Stop if a required package has no versionable commit.

## Create the release pull request

The [Draft new release workflow](.github/workflows/draft-new-release.yml) creates the release pull request.

1. Open **Draft new release** in GitHub Actions.
2. Select `develop`.
3. Enter the Linear release ticket ID.
4. Enter the Slack message URL.
5. Select the version mode. Use `normal` unless the release plan says otherwise.
6. Get approval to start the workflow.
7. Start the workflow.
8. Wait for the `release/X.Y.Z` pull request into `main`. In `beta` mode, the branch is `release/X.Y.Z-beta.N`.
9. Record the generated package versions in the Linear release ticket.
10. Confirm that the workflow posted the pull request in the selected Slack thread.

For a hotfix, select the approved `hotfix/NAME` branch instead of `develop`.

The version modes:

| Mode | Result | Example |
|---|---|---|
| `normal` | The next version from the commits. A package that is already a pre-release gets the next pre-release number. | `4.0.0-dev.1` to `4.0.0-dev.2` |
| `beta` | A beta pre-release. | `4.0.0-dev.1` to `4.0.0-beta.0` |
| `graduate` | A pre-release becomes the stable version. | `4.0.0-beta.0` to `4.0.0` |

pub.dev does not give a pre-release to an app that asks for `^4.0.0`. The app must ask for the pre-release, for example `^4.0.0-beta.0`. GitHub marks the monorepo release of a pre-release as a pre-release, so it does not become the latest release.

## Review the release pull request

1. Review every version change.
2. Review every changelog change.
3. Review the **Release packages** table in the workflow summary.
4. Confirm that all required checks pass.
5. Confirm that the `melos publish --dry-run` check passes.
6. Read the pre-release sanity result in the Slack thread. The **Pre-release sanity** workflow runs a
   Flutter subset of the rig scenarios on the release pull request head. The result is advisory.
   Investigate a failure before you merge.
7. Confirm that the package list matches the Linear release ticket.
8. Get approval to merge the release pull request.
9. Merge the pull request with a merge commit.

Do not merge when a package, version, or changelog entry is unexpected.

## Publish the release

The merge starts the
[Publish new github release workflow](.github/workflows/publish-new-release.yml).

The workflow does these actions:

1. It runs all monorepo unit test suites on the merged release commit before creating any tag or release.
2. It creates the monorepo GitHub tag and release.
3. It creates one tag for each changed public package.
4. Each package tag starts the [Deploy to pub.dev workflow](.github/workflows/deploy-pubdev.yml).
5. Each package workflow runs all monorepo unit test suites on the tagged commit, then runs `flutter pub publish --dry-run`.
6. Each package workflow publishes with pub.dev OpenID Connect (OIDC).
7. Each package workflow verifies the version on pub.dev.
8. The release workflow waits until every package version is available on pub.dev.
9. The release workflow creates the `main` to `develop` pull request.
10. The release workflow posts one release message in the Slack channel.
11. The release workflow posts the result in the selected Slack thread.

OIDC gives GitHub Actions a short-lived identity. The repository does not store a pub.dev credential.

The package workflow runs all monorepo unit test suites in a read-only `test` job, then installs Flutter, waits for dependencies, and validates the
archive before requesting publication credentials. It requests the OIDC token
immediately before publishing so dependency downloads do not use that token.
The workflow pins the Flutter version used to validate release 5.5.0. Validate
future Flutter version updates before changing that pin.

## Package publication order

The release manifest puts dependencies before dependents.

The required dependency order is:

1. `rudder_sdk_flutter` comes before the integration packages.

Integration packages are Adjust, AppsFlyer, Braze, CleverTap, Facebook, Firebase, and Sprig.

The manifest sorts independent packages by package name. Integration packages have no dependency on each other.

Package workflows can start at the same time. A dependent package waits until its required version is public.

## Verify the release

1. Open the **Publish new github release** run.
2. Confirm that the run succeeded.
3. Open each **Deploy to pub.dev** run.
4. Confirm that each required version is on [pub.dev](https://pub.dev/publishers/rudderstack.com/packages).
5. Confirm that the Slack channel has one Flutter release message.
6. Confirm that the selected Slack thread has the package versions.
7. Confirm that the selected Slack thread has the back-merge pull request.
8. Read the post-release sanity result in the Slack thread. The **Post-release sanity** job runs the
   same subset against the published `rudder_sdk_flutter` version.
9. Review the back-merge pull request.
10. Get approval to merge the back-merge pull request.
11. Merge the back-merge pull request with a merge commit.
12. Add the GitHub, pub.dev, Snyk, and Sonar links to the Linear release ticket.
13. Get approval to close the Linear release ticket and the completed release
    issues.
14. Move the release ticket to `Done`.
15. Move each completed release issue to `Done`.
16. Confirm that every direct sub-issue of the release automation parent is
    `Done`.
17. Move the release automation parent to `Done`.

The following evidence shows a successful release:

| Phase | Required evidence |
| --- | --- |
| Draft | Release pull request, package table, and Slack thread message |
| Review | Green CI, a successful pub.dev dry run, and the pre-release sanity result |
| Publish | GitHub release, package tags on the merge commit, and successful package workflows |
| Verify | Expected versions on pub.dev, Slack success messages, and the post-release sanity result |
| Close | Merged back-merge pull request and completed Linear ticket |

## Recover from a failure

### Release pull request validation fails

1. Do not merge the release pull request.
2. Fix the reported cause.
3. Run the failed check again.
4. Create a new release draft if the package versions must change.

### Pre-release unit tests fail

When the pre-release `test` job fails, no release tag, package tag, GitHub release, or pub.dev publication is created.

1. Open the failed **Publish new github release** workflow and inspect the failing test output.
2. If the failure was transient, re-run the failed jobs in that workflow run.
3. If the failure is a real regression, fix it on `develop` (or on a `hotfix/*` branch from `main` for a hotfix release) and cut the next release.

### Package tag creation fails

The release workflow can reuse a tag only when it points to the expected merge commit.

1. Open the failed **Publish new github release** workflow.
2. Compare every existing release and package tag with the release merge commit.
3. Stop if an existing tag points to a different commit.
4. Fix the tag creation failure.
5. Run the failed release job again.
6. Confirm that the retry creates each missing tag and reuses each matching tag.

Do not delete or move an existing tag.

### A package publication fails

The package workflow skips publication when the exact version is already public.

1. Open the failed package workflow.
2. Copy the exact package tag.
3. Fix the reported cause.
4. Restart the package workflow:

   ```bash
   gh workflow run deploy-pubdev.yml --ref "PACKAGE_TAG"
   ```

5. Confirm that the package workflow succeeds.
6. Run the failed **Publish new github release** job again.
7. Confirm that the release posts the success messages.

Do not delete or move a package tag.

Stop if an existing tag points to a different commit.

### A Slack notification fails

1. Confirm that the release result is correct.
2. Confirm that both Slack secrets are available to the repository.
3. Confirm that the bot can post in the selected channel.
4. Re-run the **Notify Slack** job after the configuration is fixed.

A Slack failure is visible in GitHub Actions. A Slack failure does not change a package publication result.

### The back-merge has a conflict

1. Do not squash the back-merge pull request.
2. Resolve the conflict in the back-merge branch.
3. Confirm that CI passes.
4. Merge with a merge commit after approval.

## Manual publication fallback

Use manual publication only during an approved incident.

1. Confirm the exact package list and versions.
2. Check out the merged release commit.
3. Confirm that the worktree is clean.
4. Publish only changed packages.
5. Publish dependencies before dependents.
6. Confirm each version on pub.dev.
7. Record the reason and versions in the Linear release ticket.

Run the monorepo unit tests once before manual publication, then run the dry run for each changed package:

```bash
melos run setup:ci
melos exec -c 1 --dir-exists="test" --ignore="*example*" -- "flutter test --no-pub"
melos run test:web --no-select
melos clean
```

```bash
cd PACKAGE_PATH
flutter pub get
flutter pub publish --dry-run
flutter pub publish
```

The person who publishes must sign in as an authorized publisher.

## Create a hotfix

1. Open the **Create new hotfix branch** workflow.
2. Select `main`.
3. Enter a short name without the `hotfix/` prefix.
4. Put the approved fix on `hotfix/NAME`.
5. Use a `fix:` commit for the customer fix.
6. Start **Draft new release** from `hotfix/NAME` after approval.
7. Use the normal review, publish, verify, and back-merge steps.

Update the shared release page only after this guide passes review and a controlled release.
