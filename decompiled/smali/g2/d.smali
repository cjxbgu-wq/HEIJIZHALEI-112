.class final Lg2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:[C


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const-string/jumbo v0, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:"

    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    sput-object v0, Lg2/d;->a:[C

    return-void
.end method

.method static a([BLg2/j;Lg2/f;Ljava/util/Map;)Ln1/e;
    .registers 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lg2/j;",
            "Lg2/f;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Ln1/e;"
        }
    .end annotation

    move-object/from16 v0, p1

    new-instance v7, Ln1/c;

    move-object/from16 v8, p0

    invoke-direct {v7, v8}, Ln1/c;-><init>([B)V

    new-instance v9, Ljava/lang/StringBuilder;

    const/16 v1, 0x32

    invoke-direct {v9, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    new-instance v10, Ljava/util/ArrayList;

    const/4 v11, 0x1

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, -0x1

    const/4 v12, 0x0

    move v13, v1

    move v14, v2

    move v15, v14

    move-object/from16 v16, v12

    :goto_1e
    :try_start_1e
    invoke-virtual {v7}, Ln1/c;->a()I

    move-result v1

    const/4 v2, 0x4

    if-ge v1, v2, :cond_2b

    sget-object v1, Lg2/h;->d:Lg2/h;

    :goto_27
    move-object v6, v1

    goto/32 :goto_36

    :cond_2b
    invoke-virtual {v7, v2}, Ln1/c;->d(I)I

    move-result v1

    invoke-static {v1}, Lg2/h;->a(I)Lg2/h;

    move-result-object v1

    goto/32 :goto_27

    :goto_36
    sget-object v1, Lg2/d$a;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v1, v3

    packed-switch v3, :pswitch_data_fa

    invoke-virtual {v6, v0}, Lg2/h;->c(Lg2/j;)I

    move-result v3

    goto/32 :goto_8f

    :pswitch_48
    invoke-virtual {v7, v2}, Ln1/c;->d(I)I

    move-result v1

    invoke-virtual {v6, v0}, Lg2/h;->c(Lg2/j;)I

    move-result v2

    invoke-virtual {v7, v2}, Ln1/c;->d(I)I

    move-result v2

    if-ne v1, v11, :cond_8b

    invoke-static {v7, v9, v2}, Lg2/d;->d(Ln1/c;Ljava/lang/StringBuilder;I)V

    goto/32 :goto_8b

    :pswitch_5c
    invoke-static {v7}, Lg2/d;->g(Ln1/c;)I

    move-result v1

    invoke-static {v1}, Ln1/d;->b(I)Ln1/d;

    move-result-object v16

    if-eqz v16, :cond_69

    goto/32 :goto_8b

    :cond_69
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object v0

    throw v0

    :pswitch_6e
    invoke-virtual {v7}, Ln1/c;->a()I

    move-result v1

    const/16 v2, 0x10

    if-lt v1, v2, :cond_85

    const/16 v1, 0x8

    invoke-virtual {v7, v1}, Ln1/c;->d(I)I

    move-result v2

    invoke-virtual {v7, v1}, Ln1/c;->d(I)I

    move-result v1

    move v15, v1

    move v14, v2

    goto/32 :goto_8b

    :cond_85
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object v0

    throw v0

    :pswitch_8a
    move v13, v11

    :cond_8b
    :goto_8b
    :pswitch_8b
    move-object v11, v6

    goto/32 :goto_c7

    :goto_8f
    invoke-virtual {v7, v3}, Ln1/c;->d(I)I

    move-result v3

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v1, v1, v4

    if-eq v1, v11, :cond_c3

    const/4 v4, 0x2

    if-eq v1, v4, :cond_bc

    const/4 v4, 0x3

    if-eq v1, v4, :cond_ae

    if-ne v1, v2, :cond_a9

    invoke-static {v7, v9, v3}, Lg2/d;->e(Ln1/c;Ljava/lang/StringBuilder;I)V

    goto/32 :goto_8b

    :cond_a9
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object v0

    throw v0

    :cond_ae
    move-object v1, v7

    move-object v2, v9

    move-object/from16 v4, v16

    move-object v5, v10

    move-object v11, v6

    move-object/from16 v6, p3

    invoke-static/range {v1 .. v6}, Lg2/d;->c(Ln1/c;Ljava/lang/StringBuilder;ILn1/d;Ljava/util/Collection;Ljava/util/Map;)V

    goto/32 :goto_c7

    :cond_bc
    move-object v11, v6

    invoke-static {v7, v9, v3, v13}, Lg2/d;->b(Ln1/c;Ljava/lang/StringBuilder;IZ)V

    goto/32 :goto_c7

    :cond_c3
    move-object v11, v6

    invoke-static {v7, v9, v3}, Lg2/d;->f(Ln1/c;Ljava/lang/StringBuilder;I)V

    :goto_c7
    sget-object v1, Lg2/h;->d:Lg2/h;
    :try_end_c9
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1e .. :try_end_c9} :catch_f4

    if-ne v11, v1, :cond_f0

    new-instance v7, Ln1/e;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_db

    move-object v3, v12

    goto/32 :goto_dc

    :cond_db
    move-object v3, v10

    :goto_dc
    if-nez p2, :cond_e2

    move-object v4, v12

    goto/32 :goto_e7

    :cond_e2
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v0

    move-object v4, v0

    :goto_e7
    move-object v0, v7

    move-object/from16 v1, p0

    move v5, v14

    move v6, v15

    invoke-direct/range {v0 .. v6}, Ln1/e;-><init>([BLjava/lang/String;Ljava/util/List;Ljava/lang/String;II)V

    return-object v7

    :cond_f0
    const/4 v11, 0x1

    goto/32 :goto_1e

    :catch_f4
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object v0

    throw v0

    nop

    :pswitch_data_fa
    .packed-switch 0x5
        :pswitch_8b
        :pswitch_8a
        :pswitch_8a
        :pswitch_6e
        :pswitch_5c
        :pswitch_48
    .end packed-switch
.end method

.method private static b(Ln1/c;Ljava/lang/StringBuilder;IZ)V
    .registers 7

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    :goto_4
    const/4 v1, 0x1

    if-le p2, v1, :cond_2f

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result v1

    const/16 v2, 0xb

    if-lt v1, v2, :cond_2a

    invoke-virtual {p0, v2}, Ln1/c;->d(I)I

    move-result v1

    div-int/lit8 v2, v1, 0x2d

    invoke-static {v2}, Lg2/d;->h(I)C

    move-result v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/lit8 v1, v1, 0x2d

    invoke-static {v1}, Lg2/d;->h(I)C

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, -0x2

    goto/32 :goto_4

    :cond_2a
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_2f
    if-ne p2, v1, :cond_4b

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result p2

    const/4 v2, 0x6

    if-lt p2, v2, :cond_46

    invoke-virtual {p0, v2}, Ln1/c;->d(I)I

    move-result p0

    invoke-static {p0}, Lg2/d;->h(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto/32 :goto_4b

    :cond_46
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_4b
    :goto_4b
    if-eqz p3, :cond_7a

    :goto_4d
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    if-ge v0, p0, :cond_7a

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p0

    const/16 p2, 0x25

    if-ne p0, p2, :cond_75

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    sub-int/2addr p0, v1

    if-ge v0, p0, :cond_70

    add-int/lit8 p0, v0, 0x1

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p3

    if-ne p3, p2, :cond_70

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    goto/32 :goto_75

    :cond_70
    const/16 p0, 0x1d

    invoke-virtual {p1, v0, p0}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    :cond_75
    :goto_75
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_4d

    :cond_7a
    return-void
.end method

.method private static c(Ln1/c;Ljava/lang/StringBuilder;ILn1/d;Ljava/util/Collection;Ljava/util/Map;)V
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln1/c;",
            "Ljava/lang/StringBuilder;",
            "I",
            "Ln1/d;",
            "Ljava/util/Collection<",
            "[B>;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)V"
        }
    .end annotation

    shl-int/lit8 v0, p2, 0x3

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result v1

    if-gt v0, v1, :cond_39

    new-array v0, p2, [B

    const/4 v1, 0x0

    :goto_b
    if-ge v1, p2, :cond_1b

    const/16 v2, 0x8

    invoke-virtual {p0, v2}, Ln1/c;->d(I)I

    move-result v2

    int-to-byte v2, v2

    aput-byte v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_b

    :cond_1b
    if-nez p3, :cond_24

    invoke-static {v0, p5}, Ln1/l;->a([BLjava/util/Map;)Ljava/lang/String;

    move-result-object p0

    goto/32 :goto_28

    :cond_24
    invoke-virtual {p3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p0

    :goto_28
    :try_start_28
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, v0, p0}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_30
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_28 .. :try_end_30} :catch_34

    invoke-interface {p4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    :catch_34
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_39
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0
.end method

.method private static d(Ln1/c;Ljava/lang/StringBuilder;I)V
    .registers 7

    mul-int/lit8 v0, p2, 0xd

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result v1

    if-gt v0, v1, :cond_4b

    mul-int/lit8 v0, p2, 0x2

    new-array v0, v0, [B

    const/4 v1, 0x0

    :goto_d
    if-lez p2, :cond_3b

    const/16 v2, 0xd

    invoke-virtual {p0, v2}, Ln1/c;->d(I)I

    move-result v2

    div-int/lit8 v3, v2, 0x60

    shl-int/lit8 v3, v3, 0x8

    rem-int/lit8 v2, v2, 0x60

    or-int/2addr v2, v3

    const/16 v3, 0xa00

    if-ge v2, v3, :cond_26

    const v3, 0xa1a1

    goto/32 :goto_29

    :cond_26
    const v3, 0xa6a1

    :goto_29
    add-int/2addr v2, v3

    shr-int/lit8 v3, v2, 0x8

    int-to-byte v3, v3

    aput-byte v3, v0, v1

    add-int/lit8 v3, v1, 0x1

    int-to-byte v2, v2

    aput-byte v2, v0, v3

    add-int/lit8 v1, v1, 0x2

    add-int/lit8 p2, p2, -0x1

    goto/32 :goto_d

    :cond_3b
    :try_start_3b
    new-instance p0, Ljava/lang/String;

    const-string p2, "GB2312"

    invoke-direct {p0, v0, p2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_45
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_3b .. :try_end_45} :catch_46

    return-void

    :catch_46
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_4b
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0
.end method

.method private static e(Ln1/c;Ljava/lang/StringBuilder;I)V
    .registers 7

    mul-int/lit8 v0, p2, 0xd

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result v1

    if-gt v0, v1, :cond_4b

    mul-int/lit8 v0, p2, 0x2

    new-array v0, v0, [B

    const/4 v1, 0x0

    :goto_d
    if-lez p2, :cond_3b

    const/16 v2, 0xd

    invoke-virtual {p0, v2}, Ln1/c;->d(I)I

    move-result v2

    div-int/lit16 v3, v2, 0xc0

    shl-int/lit8 v3, v3, 0x8

    rem-int/lit16 v2, v2, 0xc0

    or-int/2addr v2, v3

    const/16 v3, 0x1f00

    if-ge v2, v3, :cond_26

    const v3, 0x8140

    goto/32 :goto_29

    :cond_26
    const v3, 0xc140

    :goto_29
    add-int/2addr v2, v3

    shr-int/lit8 v3, v2, 0x8

    int-to-byte v3, v3

    aput-byte v3, v0, v1

    add-int/lit8 v3, v1, 0x1

    int-to-byte v2, v2

    aput-byte v2, v0, v3

    add-int/lit8 v1, v1, 0x2

    add-int/lit8 p2, p2, -0x1

    goto/32 :goto_d

    :cond_3b
    :try_start_3b
    new-instance p0, Ljava/lang/String;

    const-string p2, "SJIS"

    invoke-direct {p0, v0, p2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_45
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_3b .. :try_end_45} :catch_46

    return-void

    :catch_46
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_4b
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0
.end method

.method private static f(Ln1/c;Ljava/lang/StringBuilder;I)V
    .registers 6

    :goto_0
    const/4 v0, 0x3

    const/16 v1, 0xa

    if-lt p2, v0, :cond_3e

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result v0

    if-lt v0, v1, :cond_39

    invoke-virtual {p0, v1}, Ln1/c;->d(I)I

    move-result v0

    const/16 v2, 0x3e8

    if-ge v0, v2, :cond_34

    div-int/lit8 v2, v0, 0x64

    invoke-static {v2}, Lg2/d;->h(I)C

    move-result v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    div-int/lit8 v2, v0, 0xa

    rem-int/2addr v2, v1

    invoke-static {v2}, Lg2/d;->h(I)C

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/lit8 v0, v0, 0xa

    invoke-static {v0}, Lg2/d;->h(I)C

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, -0x3

    goto/32 :goto_0

    :cond_34
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_39
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_3e
    const/4 v0, 0x2

    if-ne p2, v0, :cond_6c

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result p2

    const/4 v0, 0x7

    if-lt p2, v0, :cond_67

    invoke-virtual {p0, v0}, Ln1/c;->d(I)I

    move-result p0

    const/16 p2, 0x64

    if-ge p0, p2, :cond_62

    div-int/lit8 p2, p0, 0xa

    invoke-static {p2}, Lg2/d;->h(I)C

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/2addr p0, v1

    invoke-static {p0}, Lg2/d;->h(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    return-void

    :cond_62
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_67
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_6c
    const/4 v0, 0x1

    if-ne p2, v0, :cond_90

    invoke-virtual {p0}, Ln1/c;->a()I

    move-result p2

    const/4 v0, 0x4

    if-lt p2, v0, :cond_8b

    invoke-virtual {p0, v0}, Ln1/c;->d(I)I

    move-result p0

    if-ge p0, v1, :cond_86

    invoke-static {p0}, Lg2/d;->h(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto/32 :goto_90

    :cond_86
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_8b
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0

    :cond_90
    :goto_90
    return-void
.end method

.method private static g(Ln1/c;)I
    .registers 5

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ln1/c;->d(I)I

    move-result v1

    and-int/lit16 v2, v1, 0x80

    if-nez v2, :cond_d

    and-int/lit8 p0, v1, 0x7f

    return p0

    :cond_d
    and-int/lit16 v2, v1, 0xc0

    const/16 v3, 0x80

    if-ne v2, v3, :cond_1d

    invoke-virtual {p0, v0}, Ln1/c;->d(I)I

    move-result p0

    and-int/lit8 v1, v1, 0x3f

    shl-int/lit8 v0, v1, 0x8

    or-int/2addr p0, v0

    return p0

    :cond_1d
    and-int/lit16 v0, v1, 0xe0

    const/16 v2, 0xc0

    if-ne v0, v2, :cond_2f

    const/16 v0, 0x10

    invoke-virtual {p0, v0}, Ln1/c;->d(I)I

    move-result p0

    and-int/lit8 v1, v1, 0x1f

    shl-int/lit8 v0, v1, 0x10

    or-int/2addr p0, v0

    return p0

    :cond_2f
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0
.end method

.method private static h(I)C
    .registers 3

    sget-object v0, Lg2/d;->a:[C

    array-length v1, v0

    if-ge p0, v1, :cond_8

    aget-char p0, v0, p0

    return p0

    :cond_8
    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p0

    throw p0
.end method
