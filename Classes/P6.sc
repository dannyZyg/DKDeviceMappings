// Prophet-6 MIDI CC and NRPN Constants
// Based on Prophet-6 Operation Manual v2.1 - Appendix C: MIDI Implementation
//
// Usage:
//   P6.cc.lowpassFreq        // returns 102
//   P6.nrpn.lowpassFreq      // returns 45
//
// Note: NRPNs provide higher resolution and access to more parameters than CCs

P6 {
	classvar <cc, <nrpn;

	*initClass {
		// MIDI Continuous Controller (CC) Mappings
		cc = (
			// ===== STANDARD MIDI CONTROLLERS =====
			bankSelectMSB: 0,
			modWheel: 1,
			bpm: 3,
			footController: 4,
			dataEntryMSB: 6,
			midiVolume: 7,
			dataEntryLSB: 38,
			volumeLSB: 39,
			damperPedal: 64,
			brightness: 74,

			// ===== OSCILLATORS =====
			// Oscillator 1
			osc1Freq: 67,
			osc1Level: 69,
			osc1Shape: 70,
			osc1PulseWidth: 71,

			// Oscillator 2
			osc2Freq: 75,
			osc2FreqFine: 76,
			osc2Level: 77,
			osc2Shape: 78,
			osc2PulseWidth: 79,

			// Sub Oscillator & Noise
			subOscLevel: 8,
			noiseLevel: 32,  // NRPN only in manual, but listed as CC 32 implicitly

			// ===== GLIDE/PORTAMENTO =====
			glideMode: 5,
			glideOnOff: 65,

			// ===== FILTERS =====
			// Low-pass Filter
			lowpassFreq: 102,
			lowpassResonance: 103,
			lowpassKeyAmt: 104,
			lowpassVelOnOff: 105,

			// High-pass Filter
			highpassFreq: 106,
			highpassResonance: 107,
			highpassKeyAmt: 108,
			highpassVelOnOff: 109,

			// ===== ENVELOPES =====
			// VCA Envelope
			vcaEnvAmt: 40,
			vcaEnvVelAmt: 41,
			vcaEnvAttack: 43,
			vcaEnvDecay: 44,
			vcaEnvSustain: 45,
			vcaEnvRelease: 46,

			// Filter Envelope
			lowpassEnvAmt: 47,
			filterEnvAttack: 50,
			filterEnvDecay: 51,
			filterEnvSustain: 52,
			filterEnvRelease: 53,

			highpassEnvAmt: 54,

			// ===== DISTORTION =====
			distortionAmount: 9,

			// ===== ARPEGGIATOR =====
			arpOnOff: 58,
			arpMode: 59,
			arpRange: 60,
			arpTimeSignature: 62,

			// ===== NRPN / DATA =====
			dataIncrement: 96,
			dataDecrement: 97,
			nrpnParamLSB: 98,
			nrpnParamMSB: 99,
			rpnParamLSB: 100,
			rpnParamMSB: 101,

			// ===== SYSTEM =====
			allSoundOff: 120,
			resetControllers: 121,
			localControlOnOff: 122,
			allNotesOff: 123,
			omniModeOff: 124,
			omniModeOn: 125,
			monoModeOn: 126,
			polyModeOn: 127
		);

		// NRPN (Non-Registered Parameter Number) Mappings
		nrpn = (
			// ===== OSCILLATORS =====
			// Oscillator 1
			osc1Freq: 0,              // 0-60
			osc1Sync: 1,              // 0-1
			osc1Level: 2,             // 0-127
			osc1Shape: 3,             // 0-254
			osc1PulseWidth: 4,        // 0-255
			osc1SubLevel: 27,         // 0-127

			// Oscillator 2
			osc2Freq: 5,              // 0-60
			osc2FreqFine: 6,          // 0-254
			osc2Level: 7,             // 0-127
			osc2Shape: 8,             // 0-254
			osc2PulseWidth: 9,        // 0-255
			osc2LowFreq: 10,          // 0-1
			osc2KeyOnOff: 11,         // 0-1

			// Noise & Character
			noiseLevel: 32,           // 0-127
			slop: 33,                 // 0-127

			// ===== GLIDE/PORTAMENTO =====
			glideMode: 28,            // 0-3
			glideOnOff: 29,           // 0-1
			glideRate: 30,            // 0-127

			// ===== PITCH BEND =====
			pbendRange: 31,           // 0-24

			// ===== FILTERS =====
			// Low-pass Filter
			lowpassFreq: 45,          // 0-164
			lowpassResonance: 46,     // 0-255
			lowpassKeyAmt: 47,        // 0-2
			lowpassVelOn: 48,         // 0-1

			// High-pass Filter
			highpassFreq: 49,         // 0-164
			highpassResonance: 50,    // 0-255
			highpassKeyAmt: 51,       // 0-2
			highpassVelOn: 52,        // 0-1

			// ===== ENVELOPES =====
			// VCA Envelope
			vcaEnvAmt: 66,            // 0-127
			vcaEnvAttack: 67,         // 0-127
			vcaEnvDecay: 68,          // 0-127
			vcaEnvSustain: 69,        // 0-127
			vcaEnvRelease: 70,        // 0-127
			vcaEnvVelOnOff: 71,       // 0-1

			// Filter Envelope
			lowpassEnvAmt: 77,        // 0-254
			filterEnvAttack: 78,      // 0-127
			filterEnvDecay: 79,       // 0-127
			filterEnvSustain: 80,     // 0-127
			filterEnvRelease: 81,     // 0-127

			highpassEnvAmt: 82,       // 0-254

			// ===== VOICE & OUTPUT =====
			voiceVolume: 62,          // 0-127
			panSpread: 63,            // 0-127
			distortionAmt: 64,        // 0-127

			// ===== LFO =====
			lfoFreq: 88,              // 0-254
			lfoInitialAmt: 89,        // 0-255
			lfoShape: 90,             // 0-4
			lfoSync: 91,              // 0-1

			// LFO Destinations
			lfoFreq1DestOnOff: 93,    // 0-1
			lfoFreq2DestOnOff: 94,    // 0-1
			lfoPW12DestOnOff: 95,     // 0-1
			lfoAmpDestOnOff: 96,      // 0-1
			lfoLowpassDestOnOff: 97,  // 0-1
			lfoHighpassDestOnOff: 98, // 0-1

			// ===== PRESSURE (AFTERTOUCH) =====
			pressureAmt: 109,         // 0-254
			pressureFreq1DestOnOff: 110,    // 0-1
			pressureFreq2DestOnOff: 111,    // 0-1
			pressureLowpassDestOnOff: 112,  // 0-1
			pressureHighpassDestOnOff: 113, // 0-1
			pressureVCADestOnOff: 114,      // 0-1
			pressureLFOAmtDestOnOff: 115,   // 0-1

			// ===== EFFECTS =====
			// FX 1
			fx1Select: 119,           // 0-5
			fx1Mix: 120,              // 0-127
			fx1Param1: 121,           // 0-255
			fx1Param2: 122,           // 0-127
			fx1Sync: 123,             // 0-1

			// FX 2
			fx2Select: 127,           // 0-9
			fx2Mix: 128,              // 0-127
			fx2Param1: 129,           // 0-255
			fx2Param2: 130,           // 0-127
			fx2Sync: 131,             // 0-1

			// FX Global
			fxOnOff: 135,             // 0-1

			// ===== POLY MOD =====
			polyModFilterEnvAmt: 143, // 0-254
			polyModOsc2Amt: 144,      // 0-254
			polyModFreq1DestOnOff: 145,    // 0-1
			polyModShape1DestOnOff: 146,   // 0-1
			polyModPW1DestOnOff: 147,      // 0-1
			polyModLowpassDestOnOff: 148,  // 0-1
			polyModHighpassDestOnOff: 149, // 0-1

			// ===== UNISON & VOICE MODES =====
			unisonOnOff: 156,         // 0-1
			unisonMode: 157,          // 0-6
			keyMode: 158,             // 0-5

			// ===== ARPEGGIATOR =====
			arpOnOff: 160,            // 0-1
			arpMode: 161,             // 0-4
			arpRange: 162,            // 0-2
			arpTimSig: 163,           // 0-9

			// ===== TEMPO =====
			bpm: 167,                 // 30-250

			// ===== SEQUENCER =====
			seqOnOff: 168,            // 0-1
			seqLength: 169,           // 0-63
			seqMode: 170,             // 0-1
			seqPlayMode: 171,         // 0-1

			// ===== GLOBAL PARAMETERS =====
			masterFineTune: 1024,     // 0-100
			masterCoarseTune: 1025,   // 0-24
			midiChannel: 1026,        // 0-16 (0=All)
			midiClockMode: 1027,      // 0-3
			midiClockPort: 1028,      // 0-1
			midiParamSend: 1029,      // 0-2
			midiParamReceive: 1030,   // 0-2
			midiControlEnable: 1031,  // 0-1
			midiSysexEnable: 1032,    // 0-1
			midiOutSelect: 1033,      // 0-3
			localControl: 1035,       // 0-1
			potMode: 1037,            // 0-2
			seqJack: 1039,            // 0-3
			sustainPolarity: 1040,    // 0-3
			velocityResponse: 1041,   // 0-3
			aftertouchResponse: 1042, // 0-3
			monoStereo: 1043,         // 0-1
			altTuning: 1044,          // 0-16

			// ===== CONTROL NRPN (not saved in programs) =====
			seqPlayStop: 1088         // 0-1
		);
	}

	// Helper method to get program name character NRPN
	// Usage: P6.nameChar(0) // returns 236 (first character)
	*nameChar { |charIndex = 0|
		^236 + charIndex;
	}
}
