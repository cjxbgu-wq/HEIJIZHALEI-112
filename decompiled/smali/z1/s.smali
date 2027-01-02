.class final Lz1/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ln1/a;

.field private final b:Lz1/m;

.field private final c:Ljava/lang/StringBuilder;


# direct methods
.method constructor <init>(Ln1/a;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lz1/m;

    invoke-direct {v0}, Lz1/m;-><init>()V

    iput-object v0, p0, Lz1/s;->b:Lz1/m;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    iput-object p1, p0, Lz1/s;->a:Ln1/a;

    return-void
.end method

.method private b(I)Lz1/n;
    .registers 5

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/16 v2, 0xf

    if-ne v1, v2, :cond_12

    new-instance v1, Lz1/n;

    add-int/2addr p1, v0

    const/16 v0, 0x24

    invoke-direct {v1, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v1

    :cond_12
    if-lt v1, v0, :cond_21

    if-ge v1, v2, :cond_21

    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    add-int/lit8 v1, v1, 0x30

    sub-int/2addr v1, v0

    int-to-char v0, v1

    invoke-direct {v2, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v2

    :cond_21
    const/4 v0, 0x6

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/16 v2, 0x20

    if-lt v1, v2, :cond_38

    const/16 v2, 0x3a

    if-ge v1, v2, :cond_38

    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    add-int/lit8 v1, v1, 0x21

    int-to-char v0, v1

    invoke-direct {v2, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v2

    :cond_38
    packed-switch v1, :pswitch_data_6a

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "Decoding invalid alphanumeric value: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_4c
    const/16 v1, 0x2f

    goto/32 :goto_62

    :pswitch_51
    const/16 v1, 0x2e

    goto/32 :goto_62

    :pswitch_56
    const/16 v1, 0x2d

    goto/32 :goto_62

    :pswitch_5b
    const/16 v1, 0x2c

    goto/32 :goto_62

    :pswitch_60
    const/16 v1, 0x2a

    :goto_62
    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    invoke-direct {v2, p1, v1}, Lz1/n;-><init>(IC)V

    return-object v2

    nop

    :pswitch_data_6a
    .packed-switch 0x3a
        :pswitch_60
        :pswitch_5b
        :pswitch_56
        :pswitch_51
        :pswitch_4c
    .end packed-switch
.end method

.method private d(I)Lz1/n;
    .registers 6

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/16 v2, 0xf

    if-ne v1, v2, :cond_12

    new-instance v1, Lz1/n;

    add-int/2addr p1, v0

    const/16 v0, 0x24

    invoke-direct {v1, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v1

    :cond_12
    if-lt v1, v0, :cond_21

    if-ge v1, v2, :cond_21

    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    add-int/lit8 v1, v1, 0x30

    sub-int/2addr v1, v0

    int-to-char v0, v1

    invoke-direct {v2, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v2

    :cond_21
    const/4 v0, 0x7

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/16 v2, 0x40

    const/16 v3, 0x5a

    if-lt v1, v2, :cond_38

    if-ge v1, v3, :cond_38

    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    add-int/lit8 v1, v1, 0x1

    int-to-char v0, v1

    invoke-direct {v2, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v2

    :cond_38
    if-lt v1, v3, :cond_47

    const/16 v2, 0x74

    if-ge v1, v2, :cond_47

    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    add-int/2addr v1, v0

    int-to-char v0, v1

    invoke-direct {v2, p1, v0}, Lz1/n;-><init>(IC)V

    return-object v2

    :cond_47
    const/16 v0, 0x8

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    packed-switch v1, :pswitch_data_c2

    invoke-static {}, Lg1/h;->a()Lg1/h;

    move-result-object p1

    throw p1

    :pswitch_55
    const/16 v1, 0x20

    goto/32 :goto_bb

    :pswitch_5a
    const/16 v1, 0x5f

    goto/32 :goto_bb

    :pswitch_5f
    const/16 v1, 0x3f

    goto/32 :goto_bb

    :pswitch_64
    const/16 v1, 0x3e

    goto/32 :goto_bb

    :pswitch_69
    const/16 v1, 0x3d

    goto/32 :goto_bb

    :pswitch_6e
    const/16 v1, 0x3c

    goto/32 :goto_bb

    :pswitch_73
    const/16 v1, 0x3b

    goto/32 :goto_bb

    :pswitch_78
    const/16 v1, 0x3a

    goto/32 :goto_bb

    :pswitch_7d
    const/16 v1, 0x2f

    goto/32 :goto_bb

    :pswitch_82
    const/16 v1, 0x2e

    goto/32 :goto_bb

    :pswitch_87
    const/16 v1, 0x2d

    goto/32 :goto_bb

    :pswitch_8c
    const/16 v1, 0x2c

    goto/32 :goto_bb

    :pswitch_91
    const/16 v1, 0x2b

    goto/32 :goto_bb

    :pswitch_96
    const/16 v1, 0x2a

    goto/32 :goto_bb

    :pswitch_9b
    const/16 v1, 0x29

    goto/32 :goto_bb

    :pswitch_a0
    const/16 v1, 0x28

    goto/32 :goto_bb

    :pswitch_a5
    const/16 v1, 0x27

    goto/32 :goto_bb

    :pswitch_aa
    const/16 v1, 0x26

    goto/32 :goto_bb

    :pswitch_af
    const/16 v1, 0x25

    goto/32 :goto_bb

    :pswitch_b4
    const/16 v1, 0x22

    goto/32 :goto_bb

    :pswitch_b9
    const/16 v1, 0x21

    :goto_bb
    new-instance v2, Lz1/n;

    add-int/2addr p1, v0

    invoke-direct {v2, p1, v1}, Lz1/n;-><init>(IC)V

    return-object v2

    :pswitch_data_c2
    .packed-switch 0xe8
        :pswitch_b9
        :pswitch_b4
        :pswitch_af
        :pswitch_aa
        :pswitch_a5
        :pswitch_a0
        :pswitch_9b
        :pswitch_96
        :pswitch_91
        :pswitch_8c
        :pswitch_87
        :pswitch_82
        :pswitch_7d
        :pswitch_78
        :pswitch_73
        :pswitch_6e
        :pswitch_69
        :pswitch_64
        :pswitch_5f
        :pswitch_5a
        :pswitch_55
    .end packed-switch
.end method

.method private e(I)Lz1/p;
    .registers 5

    add-int/lit8 v0, p1, 0x7

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    if-le v0, v1, :cond_2d

    const/4 v0, 0x4

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result p1

    const/16 v0, 0xa

    if-nez p1, :cond_1f

    new-instance p1, Lz1/p;

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    invoke-direct {p1, v1, v0, v0}, Lz1/p;-><init>(III)V

    return-object p1

    :cond_1f
    new-instance v1, Lz1/p;

    iget-object v2, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v2}, Ln1/a;->l()I

    move-result v2

    add-int/lit8 p1, p1, -0x1

    invoke-direct {v1, v2, p1, v0}, Lz1/p;-><init>(III)V

    return-object v1

    :cond_2d
    const/4 v1, 0x7

    invoke-virtual {p0, p1, v1}, Lz1/s;->f(II)I

    move-result p1

    add-int/lit8 p1, p1, -0x8

    div-int/lit8 v1, p1, 0xb

    rem-int/lit8 p1, p1, 0xb

    new-instance v2, Lz1/p;

    invoke-direct {v2, v0, v1, p1}, Lz1/p;-><init>(III)V

    return-object v2
.end method

.method static g(Ln1/a;II)I
    .registers 7

    const/4 v0, 0x0

    move v1, v0

    :goto_2
    if-ge v0, p2, :cond_18

    add-int v2, p1, v0

    invoke-virtual {p0, v2}, Ln1/a;->g(I)Z

    move-result v2

    if-eqz v2, :cond_13

    sub-int v2, p2, v0

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    shl-int v2, v3, v2

    or-int/2addr v1, v2

    :cond_13
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_2

    :cond_18
    return v1
.end method

.method private h(I)Z
    .registers 5

    add-int/lit8 v0, p1, 0x3

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x0

    if-le v0, v1, :cond_c

    return v2

    :cond_c
    :goto_c
    if-ge p1, v0, :cond_1c

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1, p1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_17

    return v2

    :cond_17
    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_c

    :cond_1c
    const/4 p1, 0x1

    return p1
.end method

.method private i(I)Z
    .registers 6

    add-int/lit8 v0, p1, 0x1

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x0

    if-le v0, v1, :cond_c

    return v2

    :cond_c
    move v0, v2

    :goto_d
    const/4 v1, 0x5

    if-ge v0, v1, :cond_36

    add-int v1, v0, p1

    iget-object v3, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v3}, Ln1/a;->l()I

    move-result v3

    if-ge v1, v3, :cond_36

    const/4 v3, 0x2

    if-ne v0, v3, :cond_28

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    add-int/lit8 v3, p1, 0x2

    invoke-virtual {v1, v3}, Ln1/a;->g(I)Z

    move-result v1

    if-nez v1, :cond_31

    return v2

    :cond_28
    iget-object v3, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_31

    return v2

    :cond_31
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_d

    :cond_36
    const/4 p1, 0x1

    return p1
.end method

.method private j(I)Z
    .registers 6

    add-int/lit8 v0, p1, 0x1

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x0

    if-le v0, v1, :cond_c

    return v2

    :cond_c
    move v0, v2

    :goto_d
    const/4 v1, 0x4

    if-ge v0, v1, :cond_28

    add-int v1, v0, p1

    iget-object v3, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v3}, Ln1/a;->l()I

    move-result v3

    if-ge v1, v3, :cond_28

    iget-object v3, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v3, v1}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_23

    return v2

    :cond_23
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_d

    :cond_28
    const/4 p1, 0x1

    return p1
.end method

.method private k(I)Z
    .registers 7

    add-int/lit8 v0, p1, 0x5

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x0

    if-le v0, v1, :cond_c

    return v2

    :cond_c
    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/4 v3, 0x1

    const/16 v4, 0x10

    if-lt v1, v0, :cond_19

    if-ge v1, v4, :cond_19

    return v3

    :cond_19
    add-int/lit8 v0, p1, 0x6

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    if-le v0, v1, :cond_24

    return v2

    :cond_24
    const/4 v0, 0x6

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result p1

    if-lt p1, v4, :cond_30

    const/16 v0, 0x3f

    if-ge p1, v0, :cond_30

    return v3

    :cond_30
    return v2
.end method

.method private l(I)Z
    .registers 6

    add-int/lit8 v0, p1, 0x5

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x0

    if-le v0, v1, :cond_c

    return v2

    :cond_c
    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v1

    const/4 v3, 0x1

    if-lt v1, v0, :cond_19

    const/16 v0, 0x10

    if-ge v1, v0, :cond_19

    return v3

    :cond_19
    add-int/lit8 v0, p1, 0x7

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    if-le v0, v1, :cond_24

    return v2

    :cond_24
    const/4 v0, 0x7

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result v0

    const/16 v1, 0x40

    if-lt v0, v1, :cond_32

    const/16 v1, 0x74

    if-ge v0, v1, :cond_32

    return v3

    :cond_32
    add-int/lit8 v0, p1, 0x8

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    if-le v0, v1, :cond_3d

    return v2

    :cond_3d
    const/16 v0, 0x8

    invoke-virtual {p0, p1, v0}, Lz1/s;->f(II)I

    move-result p1

    const/16 v0, 0xe8

    if-lt p1, v0, :cond_4c

    const/16 v0, 0xfd

    if-ge p1, v0, :cond_4c

    return v3

    :cond_4c
    return v2
.end method

.method private m(I)Z
    .registers 5

    add-int/lit8 v0, p1, 0x7

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    const/4 v2, 0x1

    if-le v0, v1, :cond_18

    add-int/lit8 p1, p1, 0x4

    iget-object v0, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v0}, Ln1/a;->l()I

    move-result v0

    if-gt p1, v0, :cond_16

    return v2

    :cond_16
    const/4 p1, 0x0

    return p1

    :cond_18
    move v0, p1

    :goto_19
    add-int/lit8 v1, p1, 0x3

    if-ge v0, v1, :cond_2b

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1, v0}, Ln1/a;->g(I)Z

    move-result v1

    if-eqz v1, :cond_26

    return v2

    :cond_26
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_19

    :cond_2b
    iget-object p1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {p1, v1}, Ln1/a;->g(I)Z

    move-result p1

    return p1
.end method

.method private n()Lz1/l;
    .registers 4

    :goto_0
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->k(I)Z

    move-result v0

    if-eqz v0, :cond_49

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->b(I)Lz1/n;

    move-result-object v0

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/q;->a()I

    move-result v2

    invoke-virtual {v1, v2}, Lz1/m;->h(I)V

    invoke-virtual {v0}, Lz1/n;->c()Z

    move-result v1

    if-eqz v1, :cond_3d

    new-instance v0, Lz1/o;

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->a()I

    move-result v1

    iget-object v2, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lz1/o;-><init>(ILjava/lang/String;)V

    new-instance v1, Lz1/l;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lz1/l;-><init>(Lz1/o;Z)V

    return-object v1

    :cond_3d
    iget-object v1, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lz1/n;->b()C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto/32 :goto_0

    :cond_49
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->h(I)Z

    move-result v0

    if-eqz v0, :cond_63

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lz1/m;->b(I)V

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->g()V

    goto/32 :goto_97

    :cond_63
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->i(I)Z

    move-result v0

    if-eqz v0, :cond_97

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    const/4 v1, 0x5

    add-int/2addr v0, v1

    iget-object v2, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v2}, Ln1/a;->l()I

    move-result v2

    if-ge v0, v2, :cond_87

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0, v1}, Lz1/m;->b(I)V

    goto/32 :goto_92

    :cond_87
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    invoke-virtual {v0, v1}, Lz1/m;->h(I)V

    :goto_92
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->f()V

    :cond_97
    :goto_97
    new-instance v0, Lz1/l;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz1/l;-><init>(Z)V

    return-object v0
.end method

.method private o()Lz1/o;
    .registers 5

    :cond_0
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->c()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-direct {p0}, Lz1/s;->n()Lz1/l;

    move-result-object v1

    :goto_12
    invoke-virtual {v1}, Lz1/l;->b()Z

    move-result v2

    goto/32 :goto_2f

    :cond_19
    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->d()Z

    move-result v1

    if-eqz v1, :cond_28

    invoke-direct {p0}, Lz1/s;->p()Lz1/l;

    move-result-object v1

    goto/32 :goto_12

    :cond_28
    invoke-direct {p0}, Lz1/s;->q()Lz1/l;

    move-result-object v1

    goto/32 :goto_12

    :goto_2f
    iget-object v3, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v3}, Lz1/m;->a()I

    move-result v3

    if-eq v0, v3, :cond_3b

    const/4 v0, 0x1

    goto/32 :goto_3c

    :cond_3b
    const/4 v0, 0x0

    :goto_3c
    if-nez v0, :cond_40

    if-eqz v2, :cond_42

    :cond_40
    if-eqz v2, :cond_0

    :cond_42
    invoke-virtual {v1}, Lz1/l;->a()Lz1/o;

    move-result-object v0

    return-object v0
.end method

.method private p()Lz1/l;
    .registers 4

    :goto_0
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->l(I)Z

    move-result v0

    if-eqz v0, :cond_49

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->d(I)Lz1/n;

    move-result-object v0

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/q;->a()I

    move-result v2

    invoke-virtual {v1, v2}, Lz1/m;->h(I)V

    invoke-virtual {v0}, Lz1/n;->c()Z

    move-result v1

    if-eqz v1, :cond_3d

    new-instance v0, Lz1/o;

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->a()I

    move-result v1

    iget-object v2, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lz1/o;-><init>(ILjava/lang/String;)V

    new-instance v1, Lz1/l;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lz1/l;-><init>(Lz1/o;Z)V

    return-object v1

    :cond_3d
    iget-object v1, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lz1/n;->b()C

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto/32 :goto_0

    :cond_49
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->h(I)Z

    move-result v0

    if-eqz v0, :cond_63

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Lz1/m;->b(I)V

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->g()V

    goto/32 :goto_97

    :cond_63
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->i(I)Z

    move-result v0

    if-eqz v0, :cond_97

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    const/4 v1, 0x5

    add-int/2addr v0, v1

    iget-object v2, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v2}, Ln1/a;->l()I

    move-result v2

    if-ge v0, v2, :cond_87

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0, v1}, Lz1/m;->b(I)V

    goto/32 :goto_92

    :cond_87
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    iget-object v1, p0, Lz1/s;->a:Ln1/a;

    invoke-virtual {v1}, Ln1/a;->l()I

    move-result v1

    invoke-virtual {v0, v1}, Lz1/m;->h(I)V

    :goto_92
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->e()V

    :cond_97
    :goto_97
    new-instance v0, Lz1/l;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz1/l;-><init>(Z)V

    return-object v0
.end method

.method private q()Lz1/l;
    .registers 6

    :goto_0
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->m(I)Z

    move-result v0

    if-eqz v0, :cond_8e

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->e(I)Lz1/p;

    move-result-object v0

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/q;->a()I

    move-result v2

    invoke-virtual {v1, v2}, Lz1/m;->h(I)V

    invoke-virtual {v0}, Lz1/p;->d()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_5c

    invoke-virtual {v0}, Lz1/p;->e()Z

    move-result v1

    if-eqz v1, :cond_40

    new-instance v0, Lz1/o;

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->a()I

    move-result v1

    iget-object v3, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v1, v3}, Lz1/o;-><init>(ILjava/lang/String;)V

    goto/32 :goto_56

    :cond_40
    new-instance v1, Lz1/o;

    iget-object v3, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v3}, Lz1/m;->a()I

    move-result v3

    iget-object v4, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lz1/p;->c()I

    move-result v0

    invoke-direct {v1, v3, v4, v0}, Lz1/o;-><init>(ILjava/lang/String;I)V

    move-object v0, v1

    :goto_56
    new-instance v1, Lz1/l;

    invoke-direct {v1, v0, v2}, Lz1/l;-><init>(Lz1/o;Z)V

    return-object v1

    :cond_5c
    iget-object v1, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lz1/p;->b()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lz1/p;->e()Z

    move-result v1

    if-eqz v1, :cond_82

    new-instance v0, Lz1/o;

    iget-object v1, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v1}, Lz1/m;->a()I

    move-result v1

    iget-object v3, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v1, v3}, Lz1/o;-><init>(ILjava/lang/String;)V

    new-instance v1, Lz1/l;

    invoke-direct {v1, v0, v2}, Lz1/l;-><init>(Lz1/o;Z)V

    return-object v1

    :cond_82
    iget-object v1, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lz1/p;->c()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto/32 :goto_0

    :cond_8e
    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    invoke-direct {p0, v0}, Lz1/s;->j(I)Z

    move-result v0

    if-eqz v0, :cond_a5

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->e()V

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lz1/m;->b(I)V

    :cond_a5
    new-instance v0, Lz1/l;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz1/l;-><init>(Z)V

    return-object v0
.end method


# virtual methods
.method a(Ljava/lang/StringBuilder;I)Ljava/lang/String;
    .registers 7

    const/4 v0, 0x0

    move-object v1, v0

    :goto_2
    invoke-virtual {p0, p2, v1}, Lz1/s;->c(ILjava/lang/String;)Lz1/o;

    move-result-object v1

    invoke-virtual {v1}, Lz1/o;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lz1/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_13

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_13
    invoke-virtual {v1}, Lz1/o;->d()Z

    move-result v2

    if-eqz v2, :cond_24

    invoke-virtual {v1}, Lz1/o;->c()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    goto/32 :goto_25

    :cond_24
    move-object v2, v0

    :goto_25
    invoke-virtual {v1}, Lz1/q;->a()I

    move-result v3

    if-eq p2, v3, :cond_33

    invoke-virtual {v1}, Lz1/q;->a()I

    move-result p2

    move-object v1, v2

    goto/32 :goto_2

    :cond_33
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method c(ILjava/lang/String;)Lz1/o;
    .registers 5

    iget-object v0, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    if-eqz p2, :cond_d

    iget-object v0, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_d
    iget-object p2, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {p2, p1}, Lz1/m;->h(I)V

    invoke-direct {p0}, Lz1/s;->o()Lz1/o;

    move-result-object p1

    if-eqz p1, :cond_34

    invoke-virtual {p1}, Lz1/o;->d()Z

    move-result p2

    if-eqz p2, :cond_34

    new-instance p2, Lz1/o;

    iget-object v0, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {v0}, Lz1/m;->a()I

    move-result v0

    iget-object v1, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lz1/o;->c()I

    move-result p1

    invoke-direct {p2, v0, v1, p1}, Lz1/o;-><init>(ILjava/lang/String;I)V

    return-object p2

    :cond_34
    new-instance p1, Lz1/o;

    iget-object p2, p0, Lz1/s;->b:Lz1/m;

    invoke-virtual {p2}, Lz1/m;->a()I

    move-result p2

    iget-object v0, p0, Lz1/s;->c:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lz1/o;-><init>(ILjava/lang/String;)V

    return-object p1
.end method

.method f(II)I
    .registers 4

    iget-object v0, p0, Lz1/s;->a:Ln1/a;

    invoke-static {v0, p1, p2}, Lz1/s;->g(Ln1/a;II)I

    move-result p1

    return p1
.end method
