# autoRunFunc(): dlopen /data/camera/libshadowhook.so, dlopen /data/camera/libCHMP4.so, dlsym main_hook, call main_hook
# va=0x1014 size=0x84 file_offset=0x1014
# syntax: capstone AArch64; bl targets are file virtual addresses
00001014: stp      x29, x30, [sp, #-0x20]!
00001018: str      x19, [sp, #0x10]
0000101c: mov      x29, sp
00001020: adrp     x0, #0
00001024: mov      w1, #2
00001028: add      x0, x0, #0x47a
0000102c: bl       #0x10d0
00001030: bl       #0x10e0
00001034: cbz      x0, #0x1048
00001038: mov      w0, #-1
0000103c: ldr      x19, [sp, #0x10]
00001040: ldp      x29, x30, [sp], #0x20
00001044: ret      
00001048: adrp     x0, #0
0000104c: mov      w1, #2
00001050: add      x0, x0, #0x498
00001054: bl       #0x10d0
00001058: mov      x19, x0
0000105c: bl       #0x10e0
00001060: mov      x8, x0
00001064: mov      w0, #-1
00001068: cbnz     x8, #0x103c
0000106c: cbz      x19, #0x103c
00001070: adrp     x1, #0
00001074: mov      x0, x19
00001078: add      x1, x1, #0x470
0000107c: bl       #0x10f0
00001080: mov      x19, x0
00001084: bl       #0x10e0
00001088: cbnz     x0, #0x1038
0000108c: blr      x19
00001090: mov      w0, wzr
00001094: b        #0x103c
