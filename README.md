# DKDeviceMappings

A collection of simple classes that hold constants to represent hardware device mappings for things like:

- MIDI CCs or NRPNs
- Audio Interface I/O

## Installation

```supercollider
// Install from local directory
Quarks.install("~/path/to/DKDeviceMappings");

// or

// Install from github
Quarks.install("https://github.com/dannyZyg/DKDeviceMappings");

// Recompile class library
thisProcess.recompile;
```

## Supported Devices

- **P6** - Sequential Prophet-6

## Usage

```supercollider
// Access MIDI CC numbers
P6.cc.lowpassFreq        // returns 102
P6.cc.osc1Level          // returns 69
P6.cc.modWheel           // returns 1

// Access NRPN numbers (higher resolution)
P6.nrpn.lowpassFreq      // returns 45
P6.nrpn.slop             // returns 33
P6.nrpn.panSpread        // returns 63

// Use with MIDIdef
MIDIdef.cc(\p6Cutoff, { |val|
    "Cutoff: %".format(val).postln;
}, P6.cc.lowpassFreq, chan: 0);
```
## License

MIT License - see LICENSE file for details.
