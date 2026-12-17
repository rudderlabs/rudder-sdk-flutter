import 'dart:io';

// Run from the workspace root after melos run combine:coverage.
void main(List<String> args) {
  final minimum = args.length == 2 && args.first == '--min-coverage'
      ? int.tryParse(args.last)
      : null;
  if (minimum == null || minimum < 1 || minimum > 100) {
    stderr.writeln(
        'Usage: dart run tools/check_coverage.dart --min-coverage <1-100>');
    exitCode = 2;
    return;
  }

  var found = 0;
  var hit = 0;
  for (final line in File('coverage/lcov.info').readAsLinesSync()) {
    if (line.startsWith('LF:')) found += int.parse(line.substring(3));
    if (line.startsWith('LH:')) hit += int.parse(line.substring(3));
  }
  if (found <= 0 || hit < 0 || hit > found) {
    stderr.writeln('Missing or invalid line counts in coverage/lcov.info');
    exitCode = 1;
    return;
  }
  final percent = (100 * hit / found).toStringAsFixed(2);
  stdout.writeln(
      'Unit test line coverage: $percent% ($hit/$found), minimum $minimum%');
  if (100 * hit < minimum * found) exitCode = 1;
}
