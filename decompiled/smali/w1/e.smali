.class public final Lw1/e;
.super Lw1/r;
.source "SourceFile"


# static fields
.field static final e:[I


# instance fields
.field private final a:Z

.field private final b:Z

.field private final c:Ljava/lang/StringBuilder;

.field private final d:[I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x2b

    new-array v0, v0, [I

    fill-array-data v0, :array_a

    sput-object v0, Lw1/e;->e:[I

    return-void

    :array_a
    .array-data 4
        0x34
        0x121
        0x61
        0x160
        0x31
        0x130
        0x70
        0x25
        0x124
        0x64
        0x109
        0x49
        0x148
        0x19
        0x118
        0x58
        0xd
        0x10c
        0x4c
        0x1c
        0x103
        0x43
        0x142
        0x13
        0x112
        0x52
        0x7
        0x106
        0x46
        0x16
        0x181
        0xc1
        0x1c0
        0x91
        0x190
        0xd0
        0x85
        0x184
        0xc4
        0xa8
        0xa2
        0x8a
        0x2a
    .end array-data
.end method

.method public constructor <init>()V
    .registers 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lw1/e;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .registers 3

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lw1/e;-><init>(ZZ)V

    return-void
.end method

.method public constructor <init>(ZZ)V
    .registers 3

    invoke-direct {p0}, Lw1/r;-><init>()V

    iput-boolean p1, p0, Lw1/e;->a:Z

    iput-boolean p2, p0, Lw1/e;->b:Z

    new-instance p1, Ljava/lang/StringBuilder;

    const/16 p2, 0x14

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object p1, p0, Lw1/e;->c:Ljava/lang/StringBuilder;

    const/16 p1, 0x9

    new-array p1, p1, [I

    iput-object p1, p0, Lw1/e;->d:[I

    return-void
.end method

.method private static i(Ljava/lang/CharSequence;)Ljava/lang/String;
    .registers 13

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v2, 0x0

    move v3, v2

    :goto_b
    if-ge v3, v0, :cond_d0

    invoke-interface {p0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    const/16 v5, 0x2f

    const/16 v6, 0x25

    const/16 v7, 0x24

    const/16 v8, 0x2b

    if-eq v4, v8, :cond_21

    if-eq v4, v7, :cond_21

    if-eq v4, v6, :cond_21

    if-ne v4, v5, :cond_c3

    :cond_21
    add-int/lit8 v3, v3, 0x1

    invoke-interface {p0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v9

    const/16 v10, 0x5a

    const/16 v11, 0x41

    if-eq v4, v7, :cond_bc

    const/16 v7, 0x4f

    if-eq v4, v6, :cond_5c

    if-eq v4, v8, :cond_4e

    if-eq v4, v5, :cond_39

    :goto_35
    move v4, v2

    goto/32 :goto_c3

    :cond_39
    if-lt v9, v11, :cond_42

    if-gt v9, v7, :cond_42

    add-int/lit8 v9, v9, -0x20

    goto/32 :goto_c2

    :cond_42
    if-ne v9, v10, :cond_49

    const/16 v4, 0x3a

    goto/32 :goto_c3

    :cond_49
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_4e
    if-lt v9, v11, :cond_57

    if-gt v9, v10, :cond_57

    add-int/lit8 v9, v9, 0x20

    goto/32 :goto_c2

    :cond_57
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_5c
    if-lt v9, v11, :cond_67

    const/16 v4, 0x45

    if-gt v9, v4, :cond_67

    add-int/lit8 v9, v9, -0x26

    goto/32 :goto_c2

    :cond_67
    const/16 v4, 0x46

    if-lt v9, v4, :cond_74

    const/16 v4, 0x4a

    if-gt v9, v4, :cond_74

    add-int/lit8 v9, v9, -0xb

    goto/32 :goto_c2

    :cond_74
    const/16 v4, 0x4b

    if-lt v9, v4, :cond_7f

    if-gt v9, v7, :cond_7f

    add-int/lit8 v9, v9, 0x10

    goto/32 :goto_c2

    :cond_7f
    const/16 v4, 0x50

    if-lt v9, v4, :cond_8c

    const/16 v4, 0x54

    if-gt v9, v4, :cond_8c

    add-int/lit8 v9, v9, 0x2b

    goto/32 :goto_c2

    :cond_8c
    const/16 v4, 0x55

    if-ne v9, v4, :cond_93

    goto/32 :goto_35

    :cond_93
    const/16 v4, 0x56

    if-ne v9, v4, :cond_9c

    const/16 v4, 0x40

    goto/32 :goto_c3

    :cond_9c
    const/16 v4, 0x57

    if-ne v9, v4, :cond_a5

    const/16 v4, 0x60

    goto/32 :goto_c3

    :cond_a5
    const/16 v4, 0x58

    if-eq v9, v4, :cond_b7

    const/16 v4, 0x59

    if-eq v9, v4, :cond_b7

    if-ne v9, v10, :cond_b2

    goto/32 :goto_b7

    :cond_b2
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_b7
    :goto_b7
    const/16 v4, 0x7f

    goto/32 :goto_c3

    :cond_bc
    if-lt v9, v11, :cond_cb

    if-gt v9, v10, :cond_cb

    add-int/lit8 v9, v9, -0x40

    :goto_c2
    int-to-char v4, v9

    :cond_c3
    :goto_c3
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_b

    :cond_cb
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_d0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static j(Ln1/a;[I)[I
    .registers 13

    invoke-virtual {p0}, Ln1/a;->l()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Ln1/a;->j(I)I

    move-result v2

    array-length v3, p1

    move v5, v1

    move v6, v5

    move v4, v2

    :goto_d
    if-ge v2, v0, :cond_60

    invoke-virtual {p0, v2}, Ln1/a;->g(I)Z

    move-result v7

    const/4 v8, 0x1

    if-eq v7, v5, :cond_1e

    aget v7, p1, v6

    add-int/2addr v7, v8

    aput v7, p1, v6

    goto/32 :goto_5b

    :cond_1e
    add-int/lit8 v7, v3, -0x1

    if-ne v6, v7, :cond_55

    invoke-static {p1}, Lw1/e;->l([I)I

    move-result v7

    const/16 v9, 0x94

    const/4 v10, 0x2

    if-ne v7, v9, :cond_41

    sub-int v7, v2, v4

    div-int/2addr v7, v10

    sub-int v7, v4, v7

    invoke-static {v1, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    invoke-virtual {p0, v7, v4, v1}, Ln1/a;->n(IIZ)Z

    move-result v7

    if-eqz v7, :cond_41

    new-array p0, v10, [I

    aput v4, p0, v1

    aput v2, p0, v8

    return-object p0

    :cond_41
    aget v7, p1, v1

    aget v9, p1, v8

    add-int/2addr v7, v9

    add-int/2addr v4, v7

    add-int/lit8 v7, v6, -0x1

    invoke-static {p1, v10, p1, v1, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    aput v1, p1, v7

    aput v1, p1, v6

    add-int/lit8 v6, v6, -0x1

    goto/32 :goto_57

    :cond_55
    add-int/lit8 v6, v6, 0x1

    :goto_57
    aput v8, p1, v6

    xor-int/lit8 v5, v5, 0x1

    :goto_5b
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_d

    :cond_60
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0
.end method

.method private static k(I)C
    .registers 4

    const/4 v0, 0x0

    :goto_1
    sget-object v1, Lw1/e;->e:[I

    array-length v2, v1

    if-ge v0, v2, :cond_16

    aget v1, v1, v0

    if-ne v1, p0, :cond_11

    const-string p0, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%"

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result p0

    return p0

    :cond_11
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_1

    :cond_16
    const/16 v0, 0x94

    if-ne p0, v0, :cond_1d

    const/16 p0, 0x2a

    return p0

    :cond_1d
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0
.end method

.method private static l([I)I
    .registers 11

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    :goto_3
    const v3, 0x7fffffff

    array-length v4, p0

    move v5, v1

    :goto_8
    if-ge v5, v4, :cond_16

    aget v6, p0, v5

    if-ge v6, v3, :cond_11

    if-le v6, v2, :cond_11

    move v3, v6

    :cond_11
    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_8

    :cond_16
    move v2, v1

    move v4, v2

    move v5, v4

    move v6, v5

    :goto_1a
    if-ge v2, v0, :cond_2f

    aget v7, p0, v2

    if-le v7, v3, :cond_2a

    add-int/lit8 v8, v0, -0x1

    sub-int/2addr v8, v2

    const/4 v9, 0x1

    shl-int v8, v9, v8

    or-int/2addr v5, v8

    add-int/lit8 v4, v4, 0x1

    add-int/2addr v6, v7

    :cond_2a
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_1a

    :cond_2f
    const/4 v2, 0x3

    const/4 v7, -0x1

    if-ne v4, v2, :cond_48

    :goto_33
    if-ge v1, v0, :cond_47

    if-lez v4, :cond_47

    aget v2, p0, v1

    if-le v2, v3, :cond_42

    add-int/lit8 v4, v4, -0x1

    shl-int/lit8 v2, v2, 0x1

    if-lt v2, v6, :cond_42

    return v7

    :cond_42
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_33

    :cond_47
    return v5

    :cond_48
    if-gt v4, v2, :cond_4b

    return v7

    :cond_4b
    move v2, v3

    goto/32 :goto_3
.end method


# virtual methods
.method public d(ILn1/a;Ljava/util/Map;)Lg1/q;
    .registers 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ln1/a;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Lg1/q;"
        }
    .end annotation

    iget-object p3, p0, Lw1/e;->d:[I

    const/4 v0, 0x0

    invoke-static {p3, v0}, Ljava/util/Arrays;->fill([II)V

    iget-object v1, p0, Lw1/e;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    invoke-static {p2, p3}, Lw1/e;->j(Ln1/a;[I)[I

    move-result-object v2

    const/4 v3, 0x1

    aget v4, v2, v3

    invoke-virtual {p2, v4}, Ln1/a;->j(I)I

    move-result v4

    invoke-virtual {p2}, Ln1/a;->l()I

    move-result v5

    :goto_1a
    invoke-static {p2, v4, p3}, Lw1/r;->g(Ln1/a;I[I)V

    invoke-static {p3}, Lw1/e;->l([I)I

    move-result v6

    if-ltz v6, :cond_e1

    invoke-static {v6}, Lw1/e;->k(I)C

    move-result v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    array-length v7, p3

    move v8, v0

    move v9, v4

    :goto_2d
    if-ge v8, v7, :cond_37

    aget v10, p3, v8

    add-int/2addr v9, v10

    add-int/lit8 v8, v8, 0x1

    goto/32 :goto_2d

    :cond_37
    invoke-virtual {p2, v9}, Ln1/a;->j(I)I

    move-result v7

    const/16 v8, 0x2a

    if-ne v6, v8, :cond_dd

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result p2

    sub-int/2addr p2, v3

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->setLength(I)V

    array-length p2, p3

    move v6, v0

    move v8, v6

    :goto_4a
    if-ge v6, p2, :cond_54

    aget v9, p3, v6

    add-int/2addr v8, v9

    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_4a

    :cond_54
    sub-int p2, v7, v4

    sub-int/2addr p2, v8

    if-eq v7, v5, :cond_64

    shl-int/2addr p2, v3

    if-lt p2, v8, :cond_5f

    goto/32 :goto_64

    :cond_5f
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p1

    throw p1

    :cond_64
    :goto_64
    iget-boolean p2, p0, Lw1/e;->a:Z

    if-eqz p2, :cond_9b

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result p2

    sub-int/2addr p2, v3

    move p3, v0

    move v5, p3

    :goto_6f
    const-string/jumbo v6, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%"

    if-ge p3, p2, :cond_84

    iget-object v7, p0, Lw1/e;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v7, p3}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result v7

    invoke-virtual {v6, v7}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    add-int/2addr v5, v6

    add-int/lit8 p3, p3, 0x1

    goto/32 :goto_6f

    :cond_84
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p3

    rem-int/lit8 v5, v5, 0x2b

    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-ne p3, v5, :cond_96

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->setLength(I)V

    goto/32 :goto_9b

    :cond_96
    invoke-static {}, Lg1/d;->a()Lg1/d;

    move-result-object p1

    throw p1

    :cond_9b
    :goto_9b
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    move-result p2

    if-eqz p2, :cond_d8

    iget-boolean p2, p0, Lw1/e;->b:Z

    if-eqz p2, :cond_ac

    invoke-static {v1}, Lw1/e;->i(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    goto/32 :goto_b0

    :cond_ac
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :goto_b0
    aget p3, v2, v3

    aget v1, v2, v0

    add-int/2addr p3, v1

    int-to-float p3, p3

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p3, v1

    int-to-float v2, v4

    int-to-float v4, v8

    div-float/2addr v4, v1

    add-float/2addr v2, v4

    new-instance v1, Lg1/q;

    const/4 v4, 0x0

    const/4 v5, 0x2

    new-array v5, v5, [Lg1/s;

    new-instance v6, Lg1/s;

    int-to-float p1, p1

    invoke-direct {v6, p3, p1}, Lg1/s;-><init>(FF)V

    aput-object v6, v5, v0

    new-instance p3, Lg1/s;

    invoke-direct {p3, v2, p1}, Lg1/s;-><init>(FF)V

    aput-object p3, v5, v3

    sget-object p1, Lg1/a;->d:Lg1/a;

    invoke-direct {v1, p2, v4, v5, p1}, Lg1/q;-><init>(Ljava/lang/String;[B[Lg1/s;Lg1/a;)V

    return-object v1

    :cond_d8
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p1

    throw p1

    :cond_dd
    move v4, v7

    goto/32 :goto_1a

    :cond_e1
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p1

    throw p1
.end method
