// DKDeviceMappings - Basic Usage Examples
// Make sure DKDeviceMappings Quark is installed and class library is recompiled

// ===== ACCESSING CONSTANTS =====

// MIDI CC numbers
P6.cc.lowpassFreq;           // 102
P6.cc.lowpassResonance;      // 103
P6.cc.modWheel;              // 1
P6.cc.osc1Level;             // 69

// NRPN numbers (higher resolution)
P6.nrpn.lowpassFreq;         // 45
P6.nrpn.lowpassResonance;    // 46
P6.nrpn.slop;                // 33 (NRPN-only parameter)
P6.nrpn.panSpread;           // 63 (NRPN-only parameter)


// ===== HELPER METHODS =====

// Sequencer step note NRPN
P6.seqStepNote(step: 1, noteNum: 1);    // 256
P6.seqStepNote(step: 5, noteNum: 2);    // 388

// Sequencer step velocity NRPN
P6.seqStepVel(step: 1, noteNum: 1);     // 320
P6.seqStepVel(step: 10, noteNum: 3);    // 585

// Program name character NRPN
P6.nameChar(0);              // 236 (first character)
P6.nameChar(10);             // 246 (11th character)


// ===== INSPECT ALL PARAMETERS =====

// View all CC mappings
P6.cc.postln;

// View all NRPN mappings
P6.nrpn.postln;

// Get specific parameter groups
P6.cc.keys.select { |key| key.asString.contains("osc1") }.postln;
P6.nrpn.keys.select { |key| key.asString.contains("filter") }.postln;
