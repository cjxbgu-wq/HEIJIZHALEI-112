# l1llll1lllll1ll::decode(unsigned char*, unsigned long)
# va=0x207e0 size=0x214 file_offset=0x207e0
# syntax: capstone AArch64; bl targets are file virtual addresses
000207e0: sub      sp, sp, #0xa0
000207e4: stp      x29, x30, [sp, #0x40]
000207e8: add      x29, sp, #0x40
000207ec: stp      x28, x27, [sp, #0x50]
000207f0: stp      x26, x25, [sp, #0x60]
000207f4: stp      x24, x23, [sp, #0x70]
000207f8: stp      x22, x21, [sp, #0x80]
000207fc: stp      x20, x19, [sp, #0x90]
00020800: mrs      x23, tpidr_el0
00020804: mov      x21, x1
00020808: ldr      x8, [x23, #0x28]
0002080c: mov      x19, x0
00020810: mov      w1, #1
00020814: mov      x20, x2
00020818: stur     x8, [x29, #-8]
0002081c: ldr      x0, [x0, #0x20]
00020820: bl       #0x85690
00020824: mov      x22, x0
00020828: tbnz     x0, #0x3f, #0x209a8
0002082c: add      x0, sp, #0x18
00020830: mov      x1, xzr
00020834: str      x23, [sp, #8]
00020838: stp      xzr, xzr, [sp, #0x18]
0002083c: bl       #0x85590
00020840: ldr      x0, [x19, #0x20]
00020844: sub      x2, x29, #0x10
00020848: mov      x1, x22
0002084c: stur     xzr, [x29, #-0x10]
00020850: bl       #0x856a0
00020854: mov      x1, x21
00020858: mov      x2, x20
0002085c: bl       #0x85130
00020860: ldr      x0, [x19, #0x20]
00020864: mov      x1, x22
00020868: mov      x2, xzr
0002086c: mov      x3, x20
00020870: mov      x4, xzr
00020874: mov      w5, wzr
00020878: bl       #0x856b0
0002087c: ldr      x0, [x19, #0x20]
00020880: add      x1, sp, #0x18
00020884: mov      w2, #0x2710
00020888: stp      xzr, xzr, [sp, #0x18]
0002088c: str      xzr, [sp, #0x28]
00020890: bl       #0x856d0
00020894: tbnz     x0, #0x3f, #0x2099c
00020898: mov      x28, #-0x3f3f3f3f3f3f3f40
0002089c: mov      x22, x0
000208a0: add      x20, x19, #0x158
000208a4: add      x21, x19, #0x120
000208a8: mov      w27, #0xaa
000208ac: movk     x28, #0xc0c1
000208b0: mov      w26, #0x18
000208b4: b        #0x2091c
000208b8: umulh    x10, x9, x28
000208bc: mov      x0, x20
000208c0: lsr      x10, x10, #7
000208c4: msub     x9, x10, x27, x9
000208c8: ldr      x8, [x8, x10, lsl #3]
000208cc: nop      
000208d0: madd     x8, x9, x26, x8
000208d4: stp      x24, x23, [x8]
000208d8: str      xzr, [x8, #0x10]
000208dc: ldr      x8, [x19, #0x148]
000208e0: add      x8, x8, #1
000208e4: str      x8, [x19, #0x148]
000208e8: bl       #0x85610
000208ec: ldr      x0, [x19, #0x20]
000208f0: mov      x1, x22
000208f4: mov      w2, wzr
000208f8: bl       #0x856c0
000208fc: ldr      x0, [x19, #0x20]
00020900: add      x1, sp, #0x18
00020904: mov      w2, #0x2710
00020908: stp      xzr, xzr, [sp, #0x18]
0002090c: str      xzr, [sp, #0x28]
00020910: bl       #0x856d0
00020914: mov      x22, x0
00020918: tbnz     x0, #0x3f, #0x2099c
0002091c: ldr      x0, [x19, #0x20]
00020920: add      x2, sp, #0x10
00020924: mov      x1, x22
00020928: str      xzr, [sp, #0x10]
0002092c: bl       #0x856e0
00020930: ldr      x23, [sp, #0x10]
00020934: cbz      x23, #0x208ec
00020938: mov      x25, x0
0002093c: mov      x0, x23
00020940: bl       #0x850f0
00020944: mov      x1, x25
00020948: mov      x2, x23
0002094c: mov      x24, x0
00020950: bl       #0x85130
00020954: mov      x0, x20
00020958: bl       #0x85630
0002095c: ldp      x8, x9, [x19, #0x128]
00020960: ldp      x10, x11, [x19, #0x140]
00020964: subs     x9, x9, x8
00020968: asr      x9, x9, #3
0002096c: mul      x9, x9, x27
00020970: sub      x9, x9, #1
00020974: csel     x12, xzr, x9, eq
00020978: add      x9, x11, x10
0002097c: cmp      x12, x9
00020980: b.ne     #0x208b8
00020984: mov      x0, x21
00020988: bl       #0x85680
0002098c: ldp      x10, x9, [x19, #0x140]
00020990: ldr      x8, [x19, #0x128]
00020994: add      x9, x10, x9
00020998: b        #0x208b8
0002099c: mov      w0, wzr
000209a0: ldr      x23, [sp, #8]
000209a4: b        #0x209c0
000209a8: cmn      x22, #1
000209ac: b.ne     #0x209bc
000209b0: ldr      x0, [x19, #0x20]
000209b4: mov      w1, #2
000209b8: bl       #0x85690
000209bc: mov      w0, #1
000209c0: ldr      x8, [x23, #0x28]
000209c4: ldur     x9, [x29, #-8]
000209c8: cmp      x8, x9
000209cc: b.ne     #0x209f0
000209d0: ldp      x20, x19, [sp, #0x90]
000209d4: ldp      x22, x21, [sp, #0x80]
000209d8: ldp      x24, x23, [sp, #0x70]
000209dc: ldp      x26, x25, [sp, #0x60]
000209e0: ldp      x28, x27, [sp, #0x50]
000209e4: ldp      x29, x30, [sp, #0x40]
000209e8: add      sp, sp, #0xa0
000209ec: ret      
000209f0: bl       #0x84e00
