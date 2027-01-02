.class final Lr1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:I

.field private final b:[B


# direct methods
.method private constructor <init>(I[B)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lr1/b;->a:I

    iput-object p2, p0, Lr1/b;->b:[B

    return-void
.end method

.method static b([BLr1/e;)[Lr1/b;
    .registers 15

    invoke-virtual {p1}, Lr1/e;->d()Lr1/e$c;

    move-result-object v0

    invoke-virtual {v0}, Lr1/e$c;->a()[Lr1/e$b;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    :goto_c
    if-ge v4, v2, :cond_1a

    aget-object v6, v1, v4

    invoke-virtual {v6}, Lr1/e$b;->a()I

    move-result v6

    add-int/2addr v5, v6

    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_c

    :cond_1a
    new-array v2, v5, [Lr1/b;

    array-length v4, v1

    move v5, v3

    move v6, v5

    :goto_1f
    if-ge v5, v4, :cond_49

    aget-object v7, v1, v5

    move v8, v3

    :goto_24
    invoke-virtual {v7}, Lr1/e$b;->a()I

    move-result v9

    if-ge v8, v9, :cond_44

    invoke-virtual {v7}, Lr1/e$b;->b()I

    move-result v9

    invoke-virtual {v0}, Lr1/e$c;->b()I

    move-result v10

    add-int/2addr v10, v9

    add-int/lit8 v11, v6, 0x1

    new-instance v12, Lr1/b;

    new-array v10, v10, [B

    invoke-direct {v12, v9, v10}, Lr1/b;-><init>(I[B)V

    aput-object v12, v2, v6

    add-int/lit8 v8, v8, 0x1

    move v6, v11

    goto/32 :goto_24

    :cond_44
    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_1f

    :cond_49
    aget-object v1, v2, v3

    iget-object v1, v1, Lr1/b;->b:[B

    array-length v1, v1

    invoke-virtual {v0}, Lr1/e$c;->b()I

    move-result v0

    sub-int/2addr v1, v0

    add-int/lit8 v0, v1, -0x1

    move v4, v3

    move v5, v4

    :goto_57
    if-ge v4, v0, :cond_71

    move v7, v3

    :goto_5a
    if-ge v7, v6, :cond_6c

    aget-object v8, v2, v7

    iget-object v8, v8, Lr1/b;->b:[B

    add-int/lit8 v9, v5, 0x1

    aget-byte v5, p0, v5

    aput-byte v5, v8, v4

    add-int/lit8 v7, v7, 0x1

    move v5, v9

    goto/32 :goto_5a

    :cond_6c
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_57

    :cond_71
    invoke-virtual {p1}, Lr1/e;->i()I

    move-result p1

    const/16 v4, 0x18

    if-ne p1, v4, :cond_7d

    const/4 p1, 0x1

    goto/32 :goto_7e

    :cond_7d
    move p1, v3

    :goto_7e
    if-eqz p1, :cond_85

    const/16 v4, 0x8

    goto/32 :goto_86

    :cond_85
    move v4, v6

    :goto_86
    move v7, v3

    :goto_87
    if-ge v7, v4, :cond_99

    aget-object v8, v2, v7

    iget-object v8, v8, Lr1/b;->b:[B

    add-int/lit8 v9, v5, 0x1

    aget-byte v5, p0, v5

    aput-byte v5, v8, v0

    add-int/lit8 v7, v7, 0x1

    move v5, v9

    goto/32 :goto_87

    :cond_99
    aget-object v0, v2, v3

    iget-object v0, v0, Lr1/b;->b:[B

    array-length v0, v0

    :goto_9e
    if-ge v1, v0, :cond_cc

    move v4, v3

    :goto_a1
    if-ge v4, v6, :cond_c7

    if-eqz p1, :cond_ab

    add-int/lit8 v7, v4, 0x8

    rem-int/2addr v7, v6

    goto/32 :goto_ac

    :cond_ab
    move v7, v4

    :goto_ac
    if-eqz p1, :cond_b6

    const/4 v8, 0x7

    if-le v7, v8, :cond_b6

    add-int/lit8 v8, v1, -0x1

    goto/32 :goto_b7

    :cond_b6
    move v8, v1

    :goto_b7
    aget-object v7, v2, v7

    iget-object v7, v7, Lr1/b;->b:[B

    add-int/lit8 v9, v5, 0x1

    aget-byte v5, p0, v5

    aput-byte v5, v7, v8

    add-int/lit8 v4, v4, 0x1

    move v5, v9

    goto/32 :goto_a1

    :cond_c7
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_9e

    :cond_cc
    array-length p0, p0

    if-ne v5, p0, :cond_d0

    return-object v2

    :cond_d0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method


# virtual methods
.method a()[B
    .registers 2

    iget-object v0, p0, Lr1/b;->b:[B

    return-object v0
.end method

.method c()I
    .registers 2

    iget v0, p0, Lr1/b;->a:I

    return v0
.end method
