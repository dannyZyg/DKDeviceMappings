// Prophet-6 Control Examples
// Real-world usage with MIDIdef and MIDIOut

// ===== SETUP =====

// Initialize MIDI
MIDIClient.init;
MIDIClient.destinations.postln;  // Check available destinations

// Connect to Prophet-6 (adjust index as needed)
m = MIDIOut(0);
m.latency = 0.0;

// Set MIDI channel (0-15 for channels 1-16)
~chan = 0;


// ===== SENDING CC MESSAGES =====

// Control filter cutoff
m.control(~chan, P6.cc.lowpassFreq, 64);
m.control(~chan, P6.cc.lowpassResonance, 80);

// Control oscillator levels
m.control(~chan, P6.cc.osc1Level, 100);
m.control(~chan, P6.cc.osc2Level, 80);

// Control envelope
m.control(~chan, P6.cc.vcaEnvAttack, 30);
m.control(~chan, P6.cc.vcaEnvRelease, 60);


// ===== RECEIVING CC MESSAGES =====

// Respond to cutoff changes from Prophet-6
MIDIdef.cc(\p6Cutoff, { |val, num, chan, src|
    "Cutoff changed to: %".format(val).postln;
}, P6.cc.lowpassFreq, chan: ~chan);

// Respond to resonance changes
MIDIdef.cc(\p6Resonance, { |val|
    "Resonance: %".format(val).postln;
}, P6.cc.lowpassResonance, chan: ~chan);

// Respond to mod wheel
MIDIdef.cc(\p6ModWheel, { |val|
    "Mod Wheel: %".format(val).postln;
}, P6.cc.modWheel, chan: ~chan);


// ===== PARAMETER AUTOMATION =====

// Sweep filter cutoff
(
Routine {
    100.do { |i|
        m.control(~chan, P6.cc.lowpassFreq, i.linlin(0, 99, 0, 127).asInteger);
        0.05.wait;
    };
}.play;
)


// ===== CLEANUP =====

// Free all MIDIdefs
MIDIdef.freeAll;
