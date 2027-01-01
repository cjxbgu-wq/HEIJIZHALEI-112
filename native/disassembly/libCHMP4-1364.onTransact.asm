# l1l1l1::onTransact (Binder dispatcher, jump table for transactions 0..9)
# va=0x1eccc size=0x668 file_offset=0x1eccc
# syntax: capstone AArch64; bl targets are file virtual addresses
0001eccc: stp      x29, x30, [sp, #-0x60]!
0001ecd0: stp      x28, x27, [sp, #0x10]
0001ecd4: mov      x29, sp
0001ecd8: stp      x26, x25, [sp, #0x20]
0001ecdc: stp      x24, x23, [sp, #0x30]
0001ece0: stp      x22, x21, [sp, #0x40]
0001ece4: stp      x20, x19, [sp, #0x50]
0001ece8: sub      sp, sp, #0x480
0001ecec: mrs      x28, tpidr_el0
0001ecf0: mov      x19, x3
0001ecf4: mov      x22, x2
0001ecf8: ldr      x8, [x28, #0x28]
0001ecfc: cmp      w1, #9
0001ed00: stur     x8, [x29, #-0x10]
0001ed04: b.hi     #0x1ee0c
0001ed08: adrp     x9, #0xe000
0001ed0c: mov      w8, w1
0001ed10: add      x9, x9, #0x1e
0001ed14: adr      x10, #0x1ed24
0001ed18: ldrb     w11, [x9, x8]
0001ed1c: add      x10, x10, x11, lsl #2
0001ed20: br       x10
0001ed24: adrp     x21, #0x8b000
0001ed28: ldr      x8, [x21, #0xe30]
0001ed2c: cbz      x8, #0x1f188
0001ed30: mov      x0, x19
0001ed34: mov      w1, #-0x11
0001ed38: b        #0x1f240
0001ed3c: adrp     x1, #0x8b000
0001ed40: mov      x0, x19
0001ed44: add      x1, x1, #0xee8
0001ed48: bl       #0x850d0
0001ed4c: b        #0x1f244
0001ed50: mov      x0, x22
0001ed54: bl       #0x85420
0001ed58: adrp     x8, #0x8b000
0001ed5c: ldr      w1, [x8, #0xed0]
0001ed60: str      w0, [x8, #0xed0]
0001ed64: mov      x0, x19
0001ed68: b        #0x1f240
0001ed6c: mov      x0, x22
0001ed70: bl       #0x85420
0001ed74: mov      w20, w0
0001ed78: mov      x0, x22
0001ed7c: bl       #0x85420
0001ed80: add      w1, w0, w20
0001ed84: mov      x0, x19
0001ed88: b        #0x1f240
0001ed8c: add      x1, sp, #0x70
0001ed90: mov      x0, x22
0001ed94: str      xzr, [sp, #0x70]
0001ed98: bl       #0x854a0
0001ed9c: cbz      w0, #0x1f278
0001eda0: mov      w1, wzr
0001eda4: mov      x0, x19
0001eda8: bl       #0x852b0
0001edac: ldr      x8, [sp, #0x70]
0001edb0: cbz      x8, #0x1f244
0001edb4: ldr      x9, [x8]
0001edb8: add      x1, sp, #0x70
0001edbc: ldur     x9, [x9, #-0x18]
0001edc0: add      x0, x8, x9
0001edc4: bl       #0x84de0
0001edc8: b        #0x1f244
0001edcc: mov      x0, x22
0001edd0: bl       #0x854b0
0001edd4: mov      x0, x19
0001edd8: mov      w1, wzr
0001eddc: b        #0x1f240
0001ede0: adrp     x8, #0x8b000
0001ede4: mov      x0, x19
0001ede8: ldr      w9, [x8, #0xec8]
0001edec: add      w10, w9, #1
0001edf0: add      w11, w9, #2
0001edf4: cmp      w10, #0
0001edf8: csinc    w9, w11, w9, lt
0001edfc: and      w9, w9, #0xfffffffe
0001ee00: sub      w1, w10, w9
0001ee04: str      w1, [x8, #0xec8]
0001ee08: b        #0x1f240
0001ee0c: mov      x2, x22
0001ee10: mov      x3, x19
0001ee14: bl       #0x854c0
0001ee18: ldr      x8, [x28, #0x28]
0001ee1c: ldur     x9, [x29, #-0x10]
0001ee20: cmp      x8, x9
0001ee24: b.eq     #0x1f258
0001ee28: b        #0x1f330
0001ee2c: adrp     x8, #0x87000
0001ee30: mov      x0, x19
0001ee34: ldr      x8, [x8, #0xe10]
0001ee38: ldr      w1, [x8]
0001ee3c: bl       #0x852b0
0001ee40: adrp     x8, #0x87000
0001ee44: mov      x0, x19
0001ee48: ldr      x8, [x8, #0xe18]
0001ee4c: ldr      w1, [x8]
0001ee50: b        #0x1f240
0001ee54: mov      x0, x22
0001ee58: bl       #0x85420
0001ee5c: mov      w20, w0
0001ee60: mov      x0, x22
0001ee64: bl       #0x85420
0001ee68: mov      w21, w0
0001ee6c: mov      x0, x22
0001ee70: bl       #0x854b0
0001ee74: mov      x24, x0
0001ee78: mov      x0, x22
0001ee7c: bl       #0x854b0
0001ee80: mov      x23, x0
0001ee84: mov      x0, x22
0001ee88: bl       #0x854b0
0001ee8c: mov      x22, x0
0001ee90: mov      x0, x24
0001ee94: stp      xzr, xzr, [sp, #0x38]
0001ee98: str      xzr, [sp, #0x48]
0001ee9c: bl       #0x84e70
0001eea0: cmn      x0, #0x10
0001eea4: b.hs     #0x1f310
0001eea8: mov      x25, x0
0001eeac: cmp      x0, #0x17
0001eeb0: b.hs     #0x1eef4
0001eeb4: add      x9, sp, #0x38
0001eeb8: lsl      w8, w25, #1
0001eebc: orr      x26, x9, #1
0001eec0: strb     w8, [sp, #0x38]
0001eec4: cbnz     x25, #0x1ef14
0001eec8: b        #0x1ef24
0001eecc: adrp     x8, #0x8b000
0001eed0: ldr      w9, [x8, #0xe88]
0001eed4: add      w10, w9, #1
0001eed8: add      w11, w9, #2
0001eedc: cmp      w10, #0
0001eee0: csinc    w9, w11, w9, lt
0001eee4: and      w9, w9, #0xfffffffe
0001eee8: sub      w9, w10, w9
0001eeec: str      w9, [x8, #0xe88]
0001eef0: b        #0x1f244
0001eef4: add      x8, x25, #0x10
0001eef8: and      x27, x8, #0xfffffffffffffff0
0001eefc: mov      x0, x27
0001ef00: bl       #0x84ea0
0001ef04: orr      x8, x27, #1
0001ef08: mov      x26, x0
0001ef0c: stp      x25, x0, [sp, #0x40]
0001ef10: str      x8, [sp, #0x38]
0001ef14: mov      x0, x26
0001ef18: mov      x1, x24
0001ef1c: mov      x2, x25
0001ef20: bl       #0x85130
0001ef24: mov      x0, x23
0001ef28: strb     wzr, [x26, x25]
0001ef2c: stp      xzr, xzr, [sp, #0x20]
0001ef30: str      xzr, [sp, #0x30]
0001ef34: bl       #0x84e70
0001ef38: cmn      x0, #0x10
0001ef3c: b.hs     #0x1f318
0001ef40: mov      x24, x0
0001ef44: cmp      x0, #0x17
0001ef48: b.hs     #0x1ef64
0001ef4c: add      x9, sp, #0x20
0001ef50: lsl      w8, w24, #1
0001ef54: orr      x25, x9, #1
0001ef58: strb     w8, [sp, #0x20]
0001ef5c: cbnz     x24, #0x1ef84
0001ef60: b        #0x1ef94
0001ef64: add      x8, x24, #0x10
0001ef68: and      x26, x8, #0xfffffffffffffff0
0001ef6c: mov      x0, x26
0001ef70: bl       #0x84ea0
0001ef74: orr      x8, x26, #1
0001ef78: mov      x25, x0
0001ef7c: stp      x24, x0, [sp, #0x28]
0001ef80: str      x8, [sp, #0x20]
0001ef84: mov      x0, x25
0001ef88: mov      x1, x23
0001ef8c: mov      x2, x24
0001ef90: bl       #0x85130
0001ef94: mov      x0, x22
0001ef98: strb     wzr, [x25, x24]
0001ef9c: stp      xzr, xzr, [sp, #8]
0001efa0: str      xzr, [sp, #0x18]
0001efa4: bl       #0x84e70
0001efa8: cmn      x0, #0x10
0001efac: b.hs     #0x1f320
0001efb0: mov      x23, x0
0001efb4: cmp      x0, #0x17
0001efb8: b.hs     #0x1efd4
0001efbc: add      x9, sp, #8
0001efc0: lsl      w8, w23, #1
0001efc4: orr      x24, x9, #1
0001efc8: strb     w8, [sp, #8]
0001efcc: cbnz     x23, #0x1eff4
0001efd0: b        #0x1f004
0001efd4: add      x8, x23, #0x10
0001efd8: and      x25, x8, #0xfffffffffffffff0
0001efdc: mov      x0, x25
0001efe0: bl       #0x84ea0
0001efe4: orr      x8, x25, #1
0001efe8: mov      x24, x0
0001efec: stp      x23, x0, [sp, #0x10]
0001eff0: str      x8, [sp, #8]
0001eff4: mov      x0, x24
0001eff8: mov      x1, x22
0001effc: mov      x2, x23
0001f000: bl       #0x85130
0001f004: add      x0, sp, #0x70
0001f008: mov      w1, wzr
0001f00c: mov      w2, #0x400
0001f010: strb     wzr, [x24, x23]
0001f014: bl       #0x84e10
0001f018: ldrb     w8, [sp, #0x38]
0001f01c: add      x10, sp, #0x38
0001f020: ldr      x9, [sp, #0x48]
0001f024: orr      x10, x10, #1
0001f028: add      x0, sp, #0x70
0001f02c: mov      w4, w20
0001f030: tst      w8, #1
0001f034: mov      w5, w21
0001f038: csel     x6, x10, x9, eq
0001f03c: bl       #0x1f820
0001f040: add      x0, sp, #0x70
0001f044: stp      xzr, xzr, [sp, #0x60]
0001f048: stp      xzr, xzr, [sp, #0x50]
0001f04c: bl       #0x84e70
0001f050: cmn      x0, #0x10
0001f054: b.hs     #0x1f328
0001f058: mov      x22, x0
0001f05c: cmp      x0, #0x17
0001f060: b.hs     #0x1f07c
0001f064: add      x9, sp, #0x50
0001f068: lsl      w8, w22, #1
0001f06c: orr      x23, x9, #1
0001f070: strb     w8, [sp, #0x50]
0001f074: cbnz     x22, #0x1f09c
0001f078: b        #0x1f0ac
0001f07c: add      x8, x22, #0x10
0001f080: and      x24, x8, #0xfffffffffffffff0
0001f084: mov      x0, x24
0001f088: bl       #0x84ea0
0001f08c: orr      x8, x24, #1
0001f090: mov      x23, x0
0001f094: stp      x22, x0, [sp, #0x58]
0001f098: str      x8, [sp, #0x50]
0001f09c: add      x1, sp, #0x70
0001f0a0: mov      x0, x23
0001f0a4: mov      x2, x22
0001f0a8: bl       #0x85130
0001f0ac: add      x0, sp, #0x50
0001f0b0: add      x1, sp, #0x20
0001f0b4: add      x2, sp, #8
0001f0b8: add      x3, sp, #0x68
0001f0bc: strb     wzr, [x23, x22]
0001f0c0: bl       #0x854d0
0001f0c4: ldrb     w8, [sp, #0x50]
0001f0c8: mov      w22, w0
0001f0cc: tbz      w8, #0, #0x1f0d8
0001f0d0: ldr      x0, [sp, #0x60]
0001f0d4: bl       #0x84e20
0001f0d8: cbz      w22, #0x1f300
0001f0dc: mov      x0, xzr
0001f0e0: bl       #0x84f40
0001f0e4: adrp     x24, #0x87000
0001f0e8: mov      x23, x0
0001f0ec: ldr      x24, [x24, #0xdf0]
0001f0f0: mov      x0, x24
0001f0f4: bl       #0x84d90
0001f0f8: mov      w8, #0x5c80
0001f0fc: adrp     x9, #0x8b000
0001f100: movk     w8, #0x63b0, lsl #16
0001f104: adrp     x10, #0x8b000
0001f108: add      w8, w21, w8
0001f10c: adrp     x12, #0x8b000
0001f110: sxtw     x8, w8
0001f114: mov      x0, x24
0001f118: add      x11, x8, w20, sxtw
0001f11c: str      x23, [x9, #0xe90]
0001f120: str      x8, [x10, #0xe98]
0001f124: str      x11, [x12, #0xea0]
0001f128: bl       #0x84df0
0001f12c: ldr      x0, [sp, #0x68]
0001f130: adrp     x8, #0x8b000
0001f134: add      x8, x8, #0xea8
0001f138: eor      w20, w22, w20
0001f13c: ldp      q0, q1, [x0]
0001f140: stp      q0, q1, [x8]
0001f144: bl       #0x85220
0001f148: ldrb     w8, [sp, #8]
0001f14c: tbz      w8, #0, #0x1f158
0001f150: ldr      x0, [sp, #0x18]
0001f154: bl       #0x84e20
0001f158: ldrb     w8, [sp, #0x20]
0001f15c: tbnz     w8, #0, #0x1f16c
0001f160: ldrb     w8, [sp, #0x38]
0001f164: tbnz     w8, #0, #0x1f17c
0001f168: b        #0x1f238
0001f16c: ldr      x0, [sp, #0x30]
0001f170: bl       #0x84e20
0001f174: ldrb     w8, [sp, #0x38]
0001f178: tbz      w8, #0, #0x1f238
0001f17c: ldr      x0, [sp, #0x48]
0001f180: bl       #0x84e20
0001f184: b        #0x1f238
0001f188: add      x8, sp, #0x70
0001f18c: mov      x0, x22
0001f190: bl       #0x854e0
0001f194: ldr      x20, [x21, #0xe30]
0001f198: cbz      x20, #0x1f1b4
0001f19c: ldr      x8, [x20]
0001f1a0: adrp     x1, #0x8b000
0001f1a4: add      x1, x1, #0xe30
0001f1a8: ldur     x8, [x8, #-0x18]
0001f1ac: add      x0, x20, x8
0001f1b0: bl       #0x84de0
0001f1b4: ldr      x8, [x21, #0xe30]
0001f1b8: cmp      x20, x8
0001f1bc: b.eq     #0x1f1c4
0001f1c0: bl       #0x854f0
0001f1c4: ldr      x20, [sp, #0x70]
0001f1c8: add      x8, sp, #0x50
0001f1cc: str      x20, [x21, #0xe30]
0001f1d0: bl       #0x1f334
0001f1d4: ldr      x8, [sp, #0x50]
0001f1d8: str      xzr, [sp, #0x50]
0001f1dc: add      x1, sp, #0x70
0001f1e0: mov      x0, x20
0001f1e4: mov      x2, xzr
0001f1e8: mov      w3, wzr
0001f1ec: str      x8, [sp, #0x70]
0001f1f0: ldr      x8, [x20]
0001f1f4: ldr      x8, [x8, #0x30]
0001f1f8: blr      x8
0001f1fc: ldr      x8, [sp, #0x70]
0001f200: mov      w20, w0
0001f204: cbz      x8, #0x1f21c
0001f208: ldr      x9, [x8]
0001f20c: add      x1, sp, #0x70
0001f210: ldur     x9, [x9, #-0x18]
0001f214: add      x0, x8, x9
0001f218: bl       #0x84de0
0001f21c: ldr      x8, [sp, #0x50]
0001f220: cbz      x8, #0x1f238
0001f224: ldr      x9, [x8]
0001f228: add      x1, sp, #0x50
0001f22c: ldur     x9, [x9, #-0x18]
0001f230: add      x0, x8, x9
0001f234: bl       #0x84de0
0001f238: mov      x0, x19
0001f23c: mov      w1, w20
0001f240: bl       #0x852b0
0001f244: ldr      x8, [x28, #0x28]
0001f248: ldur     x9, [x29, #-0x10]
0001f24c: cmp      x8, x9
0001f250: b.ne     #0x1f330
0001f254: mov      w0, wzr
0001f258: add      sp, sp, #0x480
0001f25c: ldp      x20, x19, [sp, #0x50]
0001f260: ldp      x22, x21, [sp, #0x40]
0001f264: ldp      x24, x23, [sp, #0x30]
0001f268: ldp      x26, x25, [sp, #0x20]
0001f26c: ldp      x28, x27, [sp, #0x10]
0001f270: ldp      x29, x30, [sp], #0x60
0001f274: ret      
0001f278: ldr      x0, [sp, #0x70]
0001f27c: cbz      x0, #0x1eda0
0001f280: bl       #0x84f20
0001f284: cbz      x0, #0x1eda0
0001f288: ldr      x0, [sp, #0x70]
0001f28c: bl       #0x84f20
0001f290: mov      x20, x0
0001f294: ldr      x0, [sp, #0x70]
0001f298: bl       #0x85500
0001f29c: mov      x21, x0
0001f2a0: mov      x0, x22
0001f2a4: bl       #0x85420
0001f2a8: mov      w23, w0
0001f2ac: mov      x0, x22
0001f2b0: bl       #0x85420
0001f2b4: mov      w24, w0
0001f2b8: mov      x0, x22
0001f2bc: bl       #0x85420
0001f2c0: mov      w25, w0
0001f2c4: mov      x0, x22
0001f2c8: bl       #0x85420
0001f2cc: mov      w26, w0
0001f2d0: mov      x0, x22
0001f2d4: bl       #0x85510
0001f2d8: mov      w6, w0
0001f2dc: sxtw     x4, w20
0001f2e0: mov      w0, w23
0001f2e4: mov      w1, w24
0001f2e8: mov      w2, w25
0001f2ec: mov      w3, w26
0001f2f0: mov      x5, x21
0001f2f4: bl       #0x1f4f4
0001f2f8: mov      w1, w0
0001f2fc: b        #0x1eda4
0001f300: mov      w20, wzr
0001f304: ldrb     w8, [sp, #8]
0001f308: tbnz     w8, #0, #0x1f150
0001f30c: b        #0x1f158
0001f310: add      x0, sp, #0x38
0001f314: bl       #0x85400
0001f318: add      x0, sp, #0x20
0001f31c: bl       #0x85400
0001f320: add      x0, sp, #8
0001f324: bl       #0x85400
0001f328: add      x0, sp, #0x50
0001f32c: bl       #0x85400
0001f330: bl       #0x84e00
