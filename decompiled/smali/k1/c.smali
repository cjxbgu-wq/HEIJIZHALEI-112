.class public final Lk1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:[I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x21

    new-array v0, v0, [I

    fill-array-data v0, :array_a

    sput-object v0, Lk1/c;->a:[I

    return-void

    :array_a
    .array-data 4
        0x4
        0x6
        0x6
        0x8
        0x8
        0x8
        0x8
        0x8
        0x8
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
    .end array-data
.end method

.method private static a(Ln1/a;II)[I
    .registers 10

    new-array p2, p2, [I

    invoke-virtual {p0}, Ln1/a;->l()I

    move-result v0

    div-int/2addr v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_9
    if-ge v2, v0, :cond_2f

    move v3, v1

    move v4, v3

    :goto_d
    if-ge v3, p1, :cond_28

    mul-int v5, v2, p1

    add-int/2addr v5, v3

    invoke-virtual {p0, v5}, Ln1/a;->g(I)Z

    move-result v5

    if-eqz v5, :cond_21

    sub-int v5, p1, v3

    const/4 v6, 0x1

    sub-int/2addr v5, v6

    shl-int v5, v6, v5

    goto/32 :goto_22

    :cond_21
    move v5, v1

    :goto_22
    or-int/2addr v4, v5

    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_d

    :cond_28
    aput v4, p2, v2

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_9

    :cond_2f
    return-object p2
.end method

.method private static b(Ln1/b;II)V
    .registers 7

    const/4 v0, 0x0

    :goto_1
    if-ge v0, p2, :cond_20

    sub-int v1, p1, v0

    move v2, v1

    :goto_6
    add-int v3, p1, v0

    if-gt v2, v3, :cond_1b

    invoke-virtual {p0, v2, v1}, Ln1/b;->n(II)V

    invoke-virtual {p0, v2, v3}, Ln1/b;->n(II)V

    invoke-virtual {p0, v1, v2}, Ln1/b;->n(II)V

    invoke-virtual {p0, v3, v2}, Ln1/b;->n(II)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_6

    :cond_1b
    add-int/lit8 v0, v0, 0x2

    goto/32 :goto_1

    :cond_20
    sub-int v0, p1, p2

    invoke-virtual {p0, v0, v0}, Ln1/b;->n(II)V

    add-int/lit8 v1, v0, 0x1

    invoke-virtual {p0, v1, v0}, Ln1/b;->n(II)V

    invoke-virtual {p0, v0, v1}, Ln1/b;->n(II)V

    add-int/2addr p1, p2

    invoke-virtual {p0, p1, v0}, Ln1/b;->n(II)V

    invoke-virtual {p0, p1, v1}, Ln1/b;->n(II)V

    add-int/lit8 p2, p1, -0x1

    invoke-virtual {p0, p1, p2}, Ln1/b;->n(II)V

    return-void
.end method

.method private static c(Ln1/b;ZILn1/a;)V
    .registers 6

    div-int/lit8 p2, p2, 0x2

    const/4 v0, 0x0

    if-eqz p1, :cond_43

    :goto_5
    const/4 p1, 0x7

    if-ge v0, p1, :cond_42

    add-int/lit8 p1, p2, -0x3

    add-int/2addr p1, v0

    invoke-virtual {p3, v0}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_16

    add-int/lit8 v1, p2, -0x5

    invoke-virtual {p0, p1, v1}, Ln1/b;->n(II)V

    :cond_16
    add-int/lit8 v1, v0, 0x7

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_23

    add-int/lit8 v1, p2, 0x5

    invoke-virtual {p0, v1, p1}, Ln1/b;->n(II)V

    :cond_23
    rsub-int/lit8 v1, v0, 0x14

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_30

    add-int/lit8 v1, p2, 0x5

    invoke-virtual {p0, p1, v1}, Ln1/b;->n(II)V

    :cond_30
    rsub-int/lit8 v1, v0, 0x1b

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_3d

    add-int/lit8 v1, p2, -0x5

    invoke-virtual {p0, v1, p1}, Ln1/b;->n(II)V

    :cond_3d
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_5

    :cond_42
    return-void

    :cond_43
    :goto_43
    const/16 p1, 0xa

    if-ge v0, p1, :cond_84

    add-int/lit8 p1, p2, -0x5

    add-int/2addr p1, v0

    div-int/lit8 v1, v0, 0x5

    add-int/2addr p1, v1

    invoke-virtual {p3, v0}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_58

    add-int/lit8 v1, p2, -0x7

    invoke-virtual {p0, p1, v1}, Ln1/b;->n(II)V

    :cond_58
    add-int/lit8 v1, v0, 0xa

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_65

    add-int/lit8 v1, p2, 0x7

    invoke-virtual {p0, v1, p1}, Ln1/b;->n(II)V

    :cond_65
    rsub-int/lit8 v1, v0, 0x1d

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_72

    add-int/lit8 v1, p2, 0x7

    invoke-virtual {p0, p1, v1}, Ln1/b;->n(II)V

    :cond_72
    rsub-int/lit8 v1, v0, 0x27

    invoke-virtual {p3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_7f

    add-int/lit8 v1, p2, -0x7

    invoke-virtual {p0, v1, p1}, Ln1/b;->n(II)V

    :cond_7f
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_43

    :cond_84
    return-void
.end method

.method public static d([BII)Lk1/a;
    .registers 22

    new-instance v0, Lk1/d;

    move-object/from16 v1, p0

    invoke-direct {v0, v1}, Lk1/d;-><init>([B)V

    invoke-virtual {v0}, Lk1/d;->a()Ln1/a;

    move-result-object v0

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v1

    mul-int v1, v1, p1

    div-int/lit8 v1, v1, 0x64

    const/16 v2, 0xb

    add-int/2addr v1, v2

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v3

    add-int/2addr v3, v1

    const/16 v4, 0x20

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz p2, :cond_79

    if-gez p2, :cond_27

    move v3, v6

    goto/32 :goto_28

    :cond_27
    move v3, v5

    :goto_28
    invoke-static/range {p2 .. p2}, Ljava/lang/Math;->abs(I)I

    move-result v7

    if-eqz v3, :cond_2f

    const/4 v4, 0x4

    :cond_2f
    if-gt v7, v4, :cond_64

    invoke-static {v7, v3}, Lk1/c;->i(IZ)I

    move-result v4

    sget-object v8, Lk1/c;->a:[I

    aget v8, v8, v7

    rem-int v9, v4, v8

    sub-int v9, v4, v9

    invoke-static {v0, v8}, Lk1/c;->h(Ln1/a;I)Ln1/a;

    move-result-object v0

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v10

    add-int/2addr v10, v1

    const-string/jumbo v1, "Data to large for user specified layer"

    if-gt v10, v9, :cond_5e

    if-eqz v3, :cond_c6

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v9

    shl-int/lit8 v10, v8, 0x6

    if-gt v9, v10, :cond_58

    goto/32 :goto_c6

    :cond_58
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_64
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-array v1, v6, [Ljava/lang/Object;

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v1, v5

    const-string/jumbo v2, "Illegal value %s for layers"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_79
    const/4 v7, 0x0

    move v8, v5

    move v9, v8

    :goto_7c
    if-gt v8, v4, :cond_20d

    const/4 v10, 0x3

    if-gt v8, v10, :cond_85

    move v10, v6

    goto/32 :goto_86

    :cond_85
    move v10, v5

    :goto_86
    if-eqz v10, :cond_8d

    add-int/lit8 v11, v8, 0x1

    goto/32 :goto_8e

    :cond_8d
    move v11, v8

    :goto_8e
    invoke-static {v11, v10}, Lk1/c;->i(IZ)I

    move-result v12

    if-gt v3, v12, :cond_205

    if-eqz v7, :cond_9c

    sget-object v13, Lk1/c;->a:[I

    aget v13, v13, v11

    if-eq v9, v13, :cond_a9

    :cond_9c
    sget-object v7, Lk1/c;->a:[I

    aget v7, v7, v11

    invoke-static {v0, v7}, Lk1/c;->h(Ln1/a;I)Ln1/a;

    move-result-object v9

    move-object/from16 v18, v9

    move v9, v7

    move-object/from16 v7, v18

    :cond_a9
    rem-int v13, v12, v9

    sub-int v13, v12, v13

    if-eqz v10, :cond_b7

    invoke-virtual {v7}, Ln1/a;->l()I

    move-result v14

    shl-int/lit8 v15, v9, 0x6

    if-gt v14, v15, :cond_205

    :cond_b7
    invoke-virtual {v7}, Ln1/a;->l()I

    move-result v14

    add-int/2addr v14, v1

    if-le v14, v13, :cond_c1

    goto/32 :goto_205

    :cond_c1
    move-object v0, v7

    move v8, v9

    move v3, v10

    move v7, v11

    move v4, v12

    :cond_c6
    :goto_c6
    invoke-static {v0, v4, v8}, Lk1/c;->e(Ln1/a;II)Ln1/a;

    move-result-object v1

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v0

    div-int/2addr v0, v8

    invoke-static {v3, v7, v0}, Lk1/c;->f(ZII)Ln1/a;

    move-result-object v4

    if-eqz v3, :cond_d8

    goto/32 :goto_da

    :cond_d8
    const/16 v2, 0xe

    :goto_da
    shl-int/lit8 v8, v7, 0x2

    add-int/2addr v2, v8

    new-array v8, v2, [I

    const/4 v9, 0x2

    if-eqz v3, :cond_f0

    move v10, v5

    :goto_e3
    if-ge v10, v2, :cond_ec

    aput v10, v8, v10

    add-int/lit8 v10, v10, 0x1

    goto/32 :goto_e3

    :cond_ec
    move v10, v2

    goto/32 :goto_116

    :cond_f0
    add-int/lit8 v10, v2, 0x1

    div-int/lit8 v11, v2, 0x2

    add-int/lit8 v12, v11, -0x1

    div-int/lit8 v12, v12, 0xf

    mul-int/2addr v12, v9

    add-int/2addr v10, v12

    div-int/lit8 v12, v10, 0x2

    move v13, v5

    :goto_fd
    if-ge v13, v11, :cond_116

    div-int/lit8 v14, v13, 0xf

    add-int/2addr v14, v13

    sub-int v15, v11, v13

    sub-int/2addr v15, v6

    sub-int v16, v12, v14

    add-int/lit8 v16, v16, -0x1

    aput v16, v8, v15

    add-int v15, v11, v13

    add-int/2addr v14, v12

    add-int/2addr v14, v6

    aput v14, v8, v15

    add-int/lit8 v13, v13, 0x1

    goto/32 :goto_fd

    :cond_116
    :goto_116
    new-instance v11, Ln1/b;

    invoke-direct {v11, v10}, Ln1/b;-><init>(I)V

    move v12, v5

    move v13, v12

    :goto_11d
    if-ge v12, v7, :cond_1b5

    sub-int v14, v7, v12

    shl-int/2addr v14, v9

    if-eqz v3, :cond_129

    const/16 v15, 0x9

    goto/32 :goto_12b

    :cond_129
    const/16 v15, 0xc

    :goto_12b
    add-int/2addr v14, v15

    move v15, v5

    :goto_12d
    if-ge v15, v14, :cond_1aa

    shl-int/lit8 v16, v15, 0x1

    :goto_131
    if-ge v5, v9, :cond_1a2

    add-int v17, v13, v16

    add-int v6, v17, v5

    invoke-virtual {v1, v6}, Ln1/a;->g(I)Z

    move-result v6

    if-eqz v6, :cond_149

    shl-int/lit8 v6, v12, 0x1

    add-int v17, v6, v5

    aget v9, v8, v17

    add-int/2addr v6, v15

    aget v6, v8, v6

    invoke-virtual {v11, v9, v6}, Ln1/b;->n(II)V

    :cond_149
    shl-int/lit8 v6, v14, 0x1

    add-int/2addr v6, v13

    add-int v6, v6, v16

    add-int/2addr v6, v5

    invoke-virtual {v1, v6}, Ln1/a;->g(I)Z

    move-result v6

    if-eqz v6, :cond_166

    shl-int/lit8 v6, v12, 0x1

    add-int v9, v6, v15

    aget v9, v8, v9

    add-int/lit8 v17, v2, -0x1

    sub-int v17, v17, v6

    sub-int v17, v17, v5

    aget v6, v8, v17

    invoke-virtual {v11, v9, v6}, Ln1/b;->n(II)V

    :cond_166
    shl-int/lit8 v6, v14, 0x2

    add-int/2addr v6, v13

    add-int v6, v6, v16

    add-int/2addr v6, v5

    invoke-virtual {v1, v6}, Ln1/a;->g(I)Z

    move-result v6

    if-eqz v6, :cond_181

    add-int/lit8 v6, v2, -0x1

    shl-int/lit8 v9, v12, 0x1

    sub-int/2addr v6, v9

    sub-int v9, v6, v5

    aget v9, v8, v9

    sub-int/2addr v6, v15

    aget v6, v8, v6

    invoke-virtual {v11, v9, v6}, Ln1/b;->n(II)V

    :cond_181
    mul-int/lit8 v6, v14, 0x6

    add-int/2addr v6, v13

    add-int v6, v6, v16

    add-int/2addr v6, v5

    invoke-virtual {v1, v6}, Ln1/a;->g(I)Z

    move-result v6

    if-eqz v6, :cond_19b

    add-int/lit8 v6, v2, -0x1

    shl-int/lit8 v9, v12, 0x1

    sub-int/2addr v6, v9

    sub-int/2addr v6, v15

    aget v6, v8, v6

    add-int/2addr v9, v5

    aget v9, v8, v9

    invoke-virtual {v11, v6, v9}, Ln1/b;->n(II)V

    :cond_19b
    add-int/lit8 v5, v5, 0x1

    const/4 v6, 0x1

    const/4 v9, 0x2

    goto/32 :goto_131

    :cond_1a2
    add-int/lit8 v15, v15, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x2

    goto/32 :goto_12d

    :cond_1aa
    shl-int/lit8 v5, v14, 0x3

    add-int/2addr v13, v5

    add-int/lit8 v12, v12, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x2

    goto/32 :goto_11d

    :cond_1b5
    invoke-static {v11, v3, v10, v4}, Lk1/c;->c(Ln1/b;ZILn1/a;)V

    div-int/lit8 v1, v10, 0x2

    if-eqz v3, :cond_1c3

    const/4 v2, 0x5

    invoke-static {v11, v1, v2}, Lk1/c;->b(Ln1/b;II)V

    goto/32 :goto_1f0

    :cond_1c3
    const/4 v4, 0x7

    invoke-static {v11, v1, v4}, Lk1/c;->b(Ln1/b;II)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x2

    :goto_1ca
    div-int/lit8 v8, v2, 0x2

    const/4 v12, 0x1

    sub-int/2addr v8, v12

    if-ge v5, v8, :cond_1f0

    and-int/lit8 v8, v1, 0x1

    :goto_1d2
    if-ge v8, v10, :cond_1e9

    sub-int v9, v1, v4

    invoke-virtual {v11, v9, v8}, Ln1/b;->n(II)V

    add-int v13, v1, v4

    invoke-virtual {v11, v13, v8}, Ln1/b;->n(II)V

    invoke-virtual {v11, v8, v9}, Ln1/b;->n(II)V

    invoke-virtual {v11, v8, v13}, Ln1/b;->n(II)V

    add-int/lit8 v8, v8, 0x2

    goto/32 :goto_1d2

    :cond_1e9
    add-int/lit8 v5, v5, 0xf

    add-int/lit8 v4, v4, 0x10

    goto/32 :goto_1ca

    :cond_1f0
    :goto_1f0
    new-instance v1, Lk1/a;

    invoke-direct {v1}, Lk1/a;-><init>()V

    invoke-virtual {v1, v3}, Lk1/a;->c(Z)V

    invoke-virtual {v1, v10}, Lk1/a;->f(I)V

    invoke-virtual {v1, v7}, Lk1/a;->d(I)V

    invoke-virtual {v1, v0}, Lk1/a;->b(I)V

    invoke-virtual {v1, v11}, Lk1/a;->e(Ln1/b;)V

    return-object v1

    :cond_205
    :goto_205
    move v12, v6

    add-int/lit8 v8, v8, 0x1

    move v6, v12

    const/4 v5, 0x0

    goto/32 :goto_7c

    :cond_20d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v1, "Data too large for an Aztec code"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static e(Ln1/a;II)Ln1/a;
    .registers 6

    invoke-virtual {p0}, Ln1/a;->l()I

    move-result v0

    div-int/2addr v0, p2

    new-instance v1, Lp1/d;

    invoke-static {p2}, Lk1/c;->g(I)Lp1/a;

    move-result-object v2

    invoke-direct {v1, v2}, Lp1/d;-><init>(Lp1/a;)V

    div-int v2, p1, p2

    invoke-static {p0, p2, v2}, Lk1/c;->a(Ln1/a;II)[I

    move-result-object p0

    sub-int/2addr v2, v0

    invoke-virtual {v1, p0, v2}, Lp1/d;->b([II)V

    rem-int/2addr p1, p2

    new-instance v0, Ln1/a;

    invoke-direct {v0}, Ln1/a;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Ln1/a;->c(II)V

    array-length p1, p0

    :goto_23
    if-ge v1, p1, :cond_2f

    aget v2, p0, v1

    invoke-virtual {v0, v2, p2}, Ln1/a;->c(II)V

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_23

    :cond_2f
    return-object v0
.end method

.method static f(ZII)Ln1/a;
    .registers 5

    new-instance v0, Ln1/a;

    invoke-direct {v0}, Ln1/a;-><init>()V

    const/4 v1, 0x4

    add-int/lit8 p1, p1, -0x1

    if-eqz p0, :cond_19

    const/4 p0, 0x2

    invoke-virtual {v0, p1, p0}, Ln1/a;->c(II)V

    add-int/lit8 p2, p2, -0x1

    const/4 p0, 0x6

    invoke-virtual {v0, p2, p0}, Ln1/a;->c(II)V

    const/16 p0, 0x1c

    goto/32 :goto_26

    :cond_19
    const/4 p0, 0x5

    invoke-virtual {v0, p1, p0}, Ln1/a;->c(II)V

    add-int/lit8 p2, p2, -0x1

    const/16 p0, 0xb

    invoke-virtual {v0, p2, p0}, Ln1/a;->c(II)V

    const/16 p0, 0x28

    :goto_26
    invoke-static {v0, p0, v1}, Lk1/c;->e(Ln1/a;II)Ln1/a;

    move-result-object p0

    return-object p0
.end method

.method private static g(I)Lp1/a;
    .registers 3

    const/4 v0, 0x4

    if-eq p0, v0, :cond_2f

    const/4 v0, 0x6

    if-eq p0, v0, :cond_2c

    const/16 v0, 0x8

    if-eq p0, v0, :cond_29

    const/16 v0, 0xa

    if-eq p0, v0, :cond_26

    const/16 v0, 0xc

    if-ne p0, v0, :cond_15

    sget-object p0, Lp1/a;->h:Lp1/a;

    return-object p0

    :cond_15
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    const-string/jumbo v1, "Unsupported word size "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_26
    sget-object p0, Lp1/a;->i:Lp1/a;

    return-object p0

    :cond_29
    sget-object p0, Lp1/a;->n:Lp1/a;

    return-object p0

    :cond_2c
    sget-object p0, Lp1/a;->j:Lp1/a;

    return-object p0

    :cond_2f
    sget-object p0, Lp1/a;->k:Lp1/a;

    return-object p0
.end method

.method static h(Ln1/a;I)Ln1/a;
    .registers 11

    new-instance v0, Ln1/a;

    invoke-direct {v0}, Ln1/a;-><init>()V

    invoke-virtual {p0}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x1

    shl-int v3, v2, p1

    add-int/lit8 v3, v3, -0x2

    const/4 v4, 0x0

    move v5, v4

    :goto_10
    if-ge v5, v1, :cond_45

    move v6, v4

    move v7, v6

    :goto_14
    if-ge v6, p1, :cond_2b

    add-int v8, v5, v6

    if-ge v8, v1, :cond_20

    invoke-virtual {p0, v8}, Ln1/a;->g(I)Z

    move-result v8

    if-eqz v8, :cond_26

    :cond_20
    add-int/lit8 v8, p1, -0x1

    sub-int/2addr v8, v6

    shl-int v8, v2, v8

    or-int/2addr v7, v8

    :cond_26
    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_14

    :cond_2b
    and-int v6, v7, v3

    if-ne v6, v3, :cond_37

    :goto_2f
    invoke-virtual {v0, v6, p1}, Ln1/a;->c(II)V

    add-int/lit8 v5, v5, -0x1

    goto/32 :goto_41

    :cond_37
    if-nez v6, :cond_3e

    or-int/lit8 v6, v7, 0x1

    goto/32 :goto_2f

    :cond_3e
    invoke-virtual {v0, v7, p1}, Ln1/a;->c(II)V

    :goto_41
    add-int/2addr v5, p1

    goto/32 :goto_10

    :cond_45
    return-object v0
.end method

.method private static i(IZ)I
    .registers 3

    if-eqz p1, :cond_7

    const/16 p1, 0x58

    goto/32 :goto_9

    :cond_7
    const/16 p1, 0x70

    :goto_9
    shl-int/lit8 v0, p0, 0x4

    add-int/2addr p1, v0

    mul-int/2addr p1, p0

    return p1
.end method
