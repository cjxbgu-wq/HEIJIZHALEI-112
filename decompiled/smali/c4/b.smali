.class public final Lc4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:[C


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x10

    new-array v0, v0, [C

    fill-array-data v0, :array_a

    sput-object v0, Lc4/b;->a:[C

    return-void

    :array_a
    .array-data 2
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
        0x61s
        0x62s
        0x63s
        0x64s
        0x65s
        0x66s
    .end array-data
.end method

.method public static final synthetic a([BI)I
    .registers 2

    invoke-static {p0, p1}, Lc4/b;->c([BI)I

    move-result p0

    return p0
.end method

.method public static final synthetic b(C)I
    .registers 1

    invoke-static {p0}, Lc4/b;->e(C)I

    move-result p0

    return p0
.end method

.method private static final c([BI)I
    .registers 21

    move-object/from16 v0, p0

    move/from16 v1, p1

    array-length v2, v0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    :cond_8
    :goto_8
    if-ge v4, v2, :cond_27b

    aget-byte v7, v0, v4

    const/16 v8, 0xa0

    const/16 v9, 0x7f

    const/16 v10, 0x20

    const/16 v11, 0xd

    const v12, 0xfffd

    const/16 v13, 0xa

    const/high16 v14, 0x10000

    const/16 v16, -0x1

    const/16 v17, 0x1

    if-ltz v7, :cond_a3

    add-int/lit8 v18, v6, 0x1

    if-ne v6, v1, :cond_26

    return v5

    :cond_26
    if-eq v7, v13, :cond_4d

    if-eq v7, v11, :cond_4d

    if-ltz v7, :cond_33

    if-ge v7, v10, :cond_33

    move/from16 v6, v17

    goto/32 :goto_34

    :cond_33
    const/4 v6, 0x0

    :goto_34
    if-nez v6, :cond_49

    if-gt v9, v7, :cond_3f

    if-ge v7, v8, :cond_3f

    move/from16 v6, v17

    goto/32 :goto_40

    :cond_3f
    const/4 v6, 0x0

    :goto_40
    if-eqz v6, :cond_45

    goto/32 :goto_49

    :cond_45
    const/4 v6, 0x0

    goto/32 :goto_4b

    :cond_49
    :goto_49
    move/from16 v6, v17

    :goto_4b
    if-nez v6, :cond_4f

    :cond_4d
    if-ne v7, v12, :cond_50

    :cond_4f
    return v16

    :cond_50
    if-ge v7, v14, :cond_57

    move/from16 v6, v17

    goto/32 :goto_58

    :cond_57
    const/4 v6, 0x2

    :goto_58
    add-int/2addr v5, v6

    add-int/lit8 v4, v4, 0x1

    :goto_5b
    move/from16 v6, v18

    if-ge v4, v2, :cond_8

    aget-byte v7, v0, v4

    if-ltz v7, :cond_8

    add-int/lit8 v7, v4, 0x1

    aget-byte v4, v0, v4

    add-int/lit8 v18, v6, 0x1

    if-ne v6, v1, :cond_6c

    return v5

    :cond_6c
    if-eq v4, v13, :cond_93

    if-eq v4, v11, :cond_93

    if-ltz v4, :cond_79

    if-ge v4, v10, :cond_79

    move/from16 v6, v17

    goto/32 :goto_7a

    :cond_79
    const/4 v6, 0x0

    :goto_7a
    if-nez v6, :cond_8f

    if-gt v9, v4, :cond_85

    if-ge v4, v8, :cond_85

    move/from16 v6, v17

    goto/32 :goto_86

    :cond_85
    const/4 v6, 0x0

    :goto_86
    if-eqz v6, :cond_8b

    goto/32 :goto_8f

    :cond_8b
    const/4 v6, 0x0

    goto/32 :goto_91

    :cond_8f
    :goto_8f
    move/from16 v6, v17

    :goto_91
    if-nez v6, :cond_95

    :cond_93
    if-ne v4, v12, :cond_96

    :cond_95
    return v16

    :cond_96
    if-ge v4, v14, :cond_9d

    move/from16 v4, v17

    goto/32 :goto_9e

    :cond_9d
    const/4 v4, 0x2

    :goto_9e
    add-int/2addr v5, v4

    move v4, v7

    goto/32 :goto_5b

    :cond_a3
    shr-int/lit8 v3, v7, 0x5

    const/4 v15, -0x2

    const/16 v14, 0x80

    if-ne v3, v15, :cond_113

    add-int/lit8 v3, v4, 0x1

    if-gt v2, v3, :cond_b2

    if-ne v6, v1, :cond_b1

    return v5

    :cond_b1
    return v16

    :cond_b2
    aget-byte v7, v0, v4

    aget-byte v3, v0, v3

    and-int/lit16 v15, v3, 0xc0

    if-ne v15, v14, :cond_bf

    move/from16 v15, v17

    goto/32 :goto_c0

    :cond_bf
    const/4 v15, 0x0

    :goto_c0
    if-nez v15, :cond_c6

    if-ne v6, v1, :cond_c5

    return v5

    :cond_c5
    return v16

    :cond_c6
    xor-int/lit16 v3, v3, 0xf80

    shl-int/lit8 v7, v7, 0x6

    xor-int/2addr v3, v7

    if-ge v3, v14, :cond_d1

    if-ne v6, v1, :cond_d0

    return v5

    :cond_d0
    return v16

    :cond_d1
    add-int/lit8 v7, v6, 0x1

    if-ne v6, v1, :cond_d6

    return v5

    :cond_d6
    if-eq v3, v13, :cond_fd

    if-eq v3, v11, :cond_fd

    if-ltz v3, :cond_e3

    if-ge v3, v10, :cond_e3

    move/from16 v6, v17

    goto/32 :goto_e4

    :cond_e3
    const/4 v6, 0x0

    :goto_e4
    if-nez v6, :cond_f9

    if-gt v9, v3, :cond_ef

    if-ge v3, v8, :cond_ef

    move/from16 v6, v17

    goto/32 :goto_f0

    :cond_ef
    const/4 v6, 0x0

    :goto_f0
    if-eqz v6, :cond_f5

    goto/32 :goto_f9

    :cond_f5
    const/4 v6, 0x0

    goto/32 :goto_fb

    :cond_f9
    :goto_f9
    move/from16 v6, v17

    :goto_fb
    if-nez v6, :cond_ff

    :cond_fd
    if-ne v3, v12, :cond_100

    :cond_ff
    return v16

    :cond_100
    const/high16 v6, 0x10000

    if-ge v3, v6, :cond_109

    move/from16 v15, v17

    goto/32 :goto_10a

    :cond_109
    const/4 v15, 0x2

    :goto_10a
    add-int/2addr v5, v15

    sget-object v3, Lu2/l;->a:Lu2/l;

    add-int/lit8 v4, v4, 0x2

    :goto_10f
    move v6, v7

    goto/32 :goto_8

    :cond_113
    shr-int/lit8 v3, v7, 0x4

    const v12, 0xe000

    const v8, 0xd800

    if-ne v3, v15, :cond_1b7

    add-int/lit8 v3, v4, 0x2

    if-gt v2, v3, :cond_125

    if-ne v6, v1, :cond_124

    return v5

    :cond_124
    return v16

    :cond_125
    aget-byte v7, v0, v4

    add-int/lit8 v15, v4, 0x1

    aget-byte v15, v0, v15

    and-int/lit16 v9, v15, 0xc0

    if-ne v9, v14, :cond_134

    move/from16 v9, v17

    goto/32 :goto_135

    :cond_134
    const/4 v9, 0x0

    :goto_135
    if-nez v9, :cond_13b

    if-ne v6, v1, :cond_13a

    return v5

    :cond_13a
    return v16

    :cond_13b
    aget-byte v3, v0, v3

    and-int/lit16 v9, v3, 0xc0

    if-ne v9, v14, :cond_146

    move/from16 v9, v17

    goto/32 :goto_147

    :cond_146
    const/4 v9, 0x0

    :goto_147
    if-nez v9, :cond_14d

    if-ne v6, v1, :cond_14c

    return v5

    :cond_14c
    return v16

    :cond_14d
    const v9, -0x1e080

    xor-int/2addr v3, v9

    shl-int/lit8 v9, v15, 0x6

    xor-int/2addr v3, v9

    shl-int/lit8 v7, v7, 0xc

    xor-int/2addr v3, v7

    const/16 v7, 0x800

    if-ge v3, v7, :cond_15f

    if-ne v6, v1, :cond_15e

    return v5

    :cond_15e
    return v16

    :cond_15f
    if-gt v8, v3, :cond_168

    if-ge v3, v12, :cond_168

    move/from16 v7, v17

    goto/32 :goto_169

    :cond_168
    const/4 v7, 0x0

    :goto_169
    if-eqz v7, :cond_16f

    if-ne v6, v1, :cond_16e

    return v5

    :cond_16e
    return v16

    :cond_16f
    add-int/lit8 v7, v6, 0x1

    if-ne v6, v1, :cond_174

    return v5

    :cond_174
    if-eq v3, v13, :cond_19f

    if-eq v3, v11, :cond_19f

    if-ltz v3, :cond_181

    if-ge v3, v10, :cond_181

    move/from16 v6, v17

    goto/32 :goto_182

    :cond_181
    const/4 v6, 0x0

    :goto_182
    if-nez v6, :cond_19b

    const/16 v6, 0x7f

    if-gt v6, v3, :cond_191

    const/16 v6, 0xa0

    if-ge v3, v6, :cond_191

    move/from16 v6, v17

    goto/32 :goto_192

    :cond_191
    const/4 v6, 0x0

    :goto_192
    if-eqz v6, :cond_197

    goto/32 :goto_19b

    :cond_197
    const/4 v6, 0x0

    goto/32 :goto_19d

    :cond_19b
    :goto_19b
    move/from16 v6, v17

    :goto_19d
    if-nez v6, :cond_1a4

    :cond_19f
    const v6, 0xfffd

    if-ne v3, v6, :cond_1a5

    :cond_1a4
    return v16

    :cond_1a5
    const/high16 v6, 0x10000

    if-ge v3, v6, :cond_1ae

    move/from16 v15, v17

    goto/32 :goto_1af

    :cond_1ae
    const/4 v15, 0x2

    :goto_1af
    add-int/2addr v5, v15

    sget-object v3, Lu2/l;->a:Lu2/l;

    add-int/lit8 v4, v4, 0x3

    goto/32 :goto_10f

    :cond_1b7
    shr-int/lit8 v3, v7, 0x3

    if-ne v3, v15, :cond_277

    add-int/lit8 v3, v4, 0x3

    if-gt v2, v3, :cond_1c3

    if-ne v6, v1, :cond_1c2

    return v5

    :cond_1c2
    return v16

    :cond_1c3
    aget-byte v7, v0, v4

    add-int/lit8 v9, v4, 0x1

    aget-byte v9, v0, v9

    and-int/lit16 v15, v9, 0xc0

    if-ne v15, v14, :cond_1d2

    move/from16 v15, v17

    goto/32 :goto_1d3

    :cond_1d2
    const/4 v15, 0x0

    :goto_1d3
    if-nez v15, :cond_1d9

    if-ne v6, v1, :cond_1d8

    return v5

    :cond_1d8
    return v16

    :cond_1d9
    add-int/lit8 v15, v4, 0x2

    aget-byte v15, v0, v15

    and-int/lit16 v10, v15, 0xc0

    if-ne v10, v14, :cond_1e6

    move/from16 v10, v17

    goto/32 :goto_1e7

    :cond_1e6
    const/4 v10, 0x0

    :goto_1e7
    if-nez v10, :cond_1ed

    if-ne v6, v1, :cond_1ec

    return v5

    :cond_1ec
    return v16

    :cond_1ed
    aget-byte v3, v0, v3

    and-int/lit16 v10, v3, 0xc0

    if-ne v10, v14, :cond_1f8

    move/from16 v10, v17

    goto/32 :goto_1f9

    :cond_1f8
    const/4 v10, 0x0

    :goto_1f9
    if-nez v10, :cond_1ff

    if-ne v6, v1, :cond_1fe

    return v5

    :cond_1fe
    return v16

    :cond_1ff
    const v10, 0x381f80

    xor-int/2addr v3, v10

    shl-int/lit8 v10, v15, 0x6

    xor-int/2addr v3, v10

    shl-int/lit8 v9, v9, 0xc

    xor-int/2addr v3, v9

    shl-int/lit8 v7, v7, 0x12

    xor-int/2addr v3, v7

    const v7, 0x10ffff

    if-le v3, v7, :cond_215

    if-ne v6, v1, :cond_214

    return v5

    :cond_214
    return v16

    :cond_215
    if-gt v8, v3, :cond_21e

    if-ge v3, v12, :cond_21e

    move/from16 v7, v17

    goto/32 :goto_21f

    :cond_21e
    const/4 v7, 0x0

    :goto_21f
    if-eqz v7, :cond_225

    if-ne v6, v1, :cond_224

    return v5

    :cond_224
    return v16

    :cond_225
    const/high16 v7, 0x10000

    if-ge v3, v7, :cond_22d

    if-ne v6, v1, :cond_22c

    return v5

    :cond_22c
    return v16

    :cond_22d
    add-int/lit8 v7, v6, 0x1

    if-ne v6, v1, :cond_232

    return v5

    :cond_232
    if-eq v3, v13, :cond_25f

    if-eq v3, v11, :cond_25f

    if-ltz v3, :cond_241

    const/16 v6, 0x20

    if-ge v3, v6, :cond_241

    move/from16 v6, v17

    goto/32 :goto_242

    :cond_241
    const/4 v6, 0x0

    :goto_242
    if-nez v6, :cond_25b

    const/16 v6, 0x7f

    if-gt v6, v3, :cond_251

    const/16 v6, 0xa0

    if-ge v3, v6, :cond_251

    move/from16 v6, v17

    goto/32 :goto_252

    :cond_251
    const/4 v6, 0x0

    :goto_252
    if-eqz v6, :cond_257

    goto/32 :goto_25b

    :cond_257
    const/4 v6, 0x0

    goto/32 :goto_25d

    :cond_25b
    :goto_25b
    move/from16 v6, v17

    :goto_25d
    if-nez v6, :cond_264

    :cond_25f
    const v6, 0xfffd

    if-ne v3, v6, :cond_265

    :cond_264
    return v16

    :cond_265
    const/high16 v6, 0x10000

    if-ge v3, v6, :cond_26e

    move/from16 v15, v17

    goto/32 :goto_26f

    :cond_26e
    const/4 v15, 0x2

    :goto_26f
    add-int/2addr v5, v15

    sget-object v3, Lu2/l;->a:Lu2/l;

    add-int/lit8 v4, v4, 0x4

    goto/32 :goto_10f

    :cond_277
    if-ne v6, v1, :cond_27a

    return v5

    :cond_27a
    return v16

    :cond_27b
    return v5
.end method

.method public static final d(Lb4/g;Lb4/d;II)V
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "buffer"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lb4/g;->f()[B

    move-result-object p0

    invoke-virtual {p1, p0, p2, p3}, Lb4/d;->i0([BII)Lb4/d;

    return-void
.end method

.method private static final e(C)I
    .registers 5

    const/16 v0, 0x30

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-gt v0, p0, :cond_e

    const/16 v3, 0x3a

    if-ge p0, v3, :cond_e

    move v3, v1

    goto/32 :goto_f

    :cond_e
    move v3, v2

    :goto_f
    if-eqz v3, :cond_15

    sub-int/2addr p0, v0

    goto/32 :goto_3b

    :cond_15
    const/16 v0, 0x61

    if-gt v0, p0, :cond_21

    const/16 v3, 0x67

    if-ge p0, v3, :cond_21

    move v3, v1

    goto/32 :goto_22

    :cond_21
    move v3, v2

    :goto_22
    if-eqz v3, :cond_2a

    :goto_24
    sub-int/2addr p0, v0

    add-int/lit8 p0, p0, 0xa

    goto/32 :goto_3b

    :cond_2a
    const/16 v0, 0x41

    if-gt v0, p0, :cond_35

    const/16 v3, 0x47

    if-ge p0, v3, :cond_35

    goto/32 :goto_36

    :cond_35
    move v1, v2

    :goto_36
    if-eqz v1, :cond_3c

    goto/32 :goto_24

    :goto_3b
    return p0

    :cond_3c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "Unexpected hex digit: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final f()[C
    .registers 1

    sget-object v0, Lc4/b;->a:[C

    return-object v0
.end method
