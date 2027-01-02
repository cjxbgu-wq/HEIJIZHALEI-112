# main_hook (exported); this 4-byte stub branches to initCameraHook at 0x1784c
# va=0x1c9f0 size=0x4 file_offset=0x1c9f0
# syntax: capstone AArch64; bl targets are file virtual addresses
0001c9f0: b        #0x1784c

# initCameraHook (entry prologue / first 0x160 bytes; full size 4340 bytes)
# va=0x1784c size=0x160 file_offset=0x1784c
# syntax: capstone AArch64; bl targets are file virtual addresses
0001784c: sub      sp, sp, #0x1a0
00017850: stp      x29, x30, [sp, #0x160]
00017854: stp      x24, x23, [sp, #0x170]
00017858: stp      x22, x21, [sp, #0x180]
0001785c: stp      x20, x19, [sp, #0x190]
00017860: mrs      x21, tpidr_el0
00017864: adrp     x0, #0x8b000
00017868: ldr      x8, [x21, #0x28]
0001786c: add      x0, x0, #0xda0
00017870: mov      x1, xzr
00017874: str      x8, [sp, #0x158]
00017878: bl       #0x84ec0
0001787c: bl       #0x84ed0
00017880: mov      w0, #1
00017884: mov      w1, wzr
00017888: mov      w19, #1
0001788c: bl       #0x84ee0
00017890: cbnz     w0, #0x18784
00017894: adrp     x8, #0xb000
00017898: adrp     x9, #0xa000
0001789c: mov      w10, #0xa4a4
000178a0: add      x0, sp, #0xa0
000178a4: movk     w10, #0xa2a5, lsl #16
000178a8: add      x22, sp, #0xa0
000178ac: ldr      q0, [x8, #0x390]
000178b0: mov      w8, #0xc8
000178b4: ldr      q1, [x9, #0xe70]
000178b8: add      x19, sp, #0x88
000178bc: str      w10, [sp, #0xc0]
000178c0: strb     w8, [sp, #0xc4]
000178c4: add      x8, sp, #0x88
000178c8: stp      q0, q1, [sp, #0xa0]
000178cc: bl       #0x18940
000178d0: ldrb     w8, [sp, #0x88]
000178d4: orr      x10, x19, #1
000178d8: ldr      x9, [sp, #0x98]
000178dc: tst      w8, #1
000178e0: csel     x0, x10, x9, eq
000178e4: bl       #0x17180
000178e8: adrp     x1, #0xd000
000178ec: mov      x19, x0
000178f0: add      x1, x1, #0x274
000178f4: add      x0, sp, #0xa0
000178f8: bl       #0x18c24
000178fc: add      x0, sp, #0x70
00017900: mov      w1, #0x2f
00017904: stp      xzr, xzr, [sp, #0x70]
00017908: str      xzr, [sp, #0x80]
0001790c: bl       #0x84ef0
00017910: mov      x20, xzr
00017914: mov      w23, #-0x14
00017918: ldrb     w8, [x22, x20]
0001791c: sub      w9, w23, w20
00017920: add      x0, sp, #0x70
00017924: eor      w1, w9, w8
00017928: bl       #0x84f00
0001792c: add      x20, x20, #1
00017930: cmp      x20, #0x2f
00017934: b.ne     #0x17918
00017938: adrp     x8, #0xb000
0001793c: ldrb     w9, [sp, #0x70]
00017940: ldr      x10, [sp, #0x80]
00017944: add      x11, sp, #0x70
00017948: mov      w12, #0xa8f2
0001794c: add      x0, sp, #0x140
00017950: ldr      q0, [x8, #0x180]
00017954: orr      x8, x11, #1
00017958: tst      w9, #1
0001795c: movk     w12, #0xd9b5, lsl #16
00017960: csel     x20, x8, x10, eq
00017964: add      x8, sp, #0xa0
00017968: str      q0, [sp, #0x60]
0001796c: add      x23, sp, #0xa0
00017970: str      q0, [sp, #0x140]
00017974: str      w12, [sp, #0x150]
00017978: bl       #0x18f00
0001797c: ldrb     w8, [sp, #0xa0]
00017980: orr      x10, x23, #1
00017984: ldr      x9, [sp, #0xb0]
00017988: adrp     x2, #0x19000
0001798c: add      x2, x2, #0x94
00017990: mov      x1, x20
00017994: tst      w8, #1
00017998: mov      x3, x19
0001799c: csel     x0, x10, x9, eq
000179a0: bl       #0x84f10
000179a4: ldrb     w8, [sp, #0xa0]
000179a8: tbnz     w8, #0, #0x187b0
