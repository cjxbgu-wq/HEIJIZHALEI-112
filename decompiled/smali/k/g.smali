.class public Lk/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field static e:[Ljava/lang/Object;

.field static f:I

.field static g:[Ljava/lang/Object;

.field static h:I


# instance fields
.field b:[I

.field c:[Ljava/lang/Object;

.field d:I


# direct methods
.method public constructor <init>()V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lk/c;->a:[I

    iput-object v0, p0, Lk/g;->b:[I

    sget-object v0, Lk/c;->c:[Ljava/lang/Object;

    iput-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lk/g;->d:I

    return-void
.end method

.method public constructor <init>(I)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_10

    sget-object p1, Lk/c;->a:[I

    iput-object p1, p0, Lk/g;->b:[I

    sget-object p1, Lk/c;->c:[Ljava/lang/Object;

    iput-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    goto/32 :goto_13

    :cond_10
    invoke-direct {p0, p1}, Lk/g;->a(I)V

    :goto_13
    const/4 p1, 0x0

    iput p1, p0, Lk/g;->d:I

    return-void
.end method

.method public constructor <init>(Lk/g;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/g<",
            "TK;TV;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lk/g;-><init>()V

    if-eqz p1, :cond_8

    invoke-virtual {p0, p1}, Lk/g;->j(Lk/g;)V

    :cond_8
    return-void
.end method

.method private a(I)V
    .registers 7

    const-class v0, Lk/g;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/16 v4, 0x8

    if-ne p1, v4, :cond_2e

    monitor-enter v0

    :try_start_a
    sget-object v4, Lk/g;->g:[Ljava/lang/Object;

    if-eqz v4, :cond_27

    iput-object v4, p0, Lk/g;->c:[Ljava/lang/Object;

    aget-object p1, v4, v2

    check-cast p1, [Ljava/lang/Object;

    sput-object p1, Lk/g;->g:[Ljava/lang/Object;

    aget-object p1, v4, v3

    check-cast p1, [I

    iput-object p1, p0, Lk/g;->b:[I

    aput-object v1, v4, v3

    aput-object v1, v4, v2

    sget p1, Lk/g;->h:I

    sub-int/2addr p1, v3

    sput p1, Lk/g;->h:I

    monitor-exit v0

    return-void

    :cond_27
    monitor-exit v0

    goto/32 :goto_56

    :catchall_2b
    move-exception p1

    monitor-exit v0
    :try_end_2d
    .catchall {:try_start_a .. :try_end_2d} :catchall_2b

    throw p1

    :cond_2e
    const/4 v4, 0x4

    if-ne p1, v4, :cond_56

    monitor-enter v0

    :try_start_32
    sget-object v4, Lk/g;->e:[Ljava/lang/Object;

    if-eqz v4, :cond_4f

    iput-object v4, p0, Lk/g;->c:[Ljava/lang/Object;

    aget-object p1, v4, v2

    check-cast p1, [Ljava/lang/Object;

    sput-object p1, Lk/g;->e:[Ljava/lang/Object;

    aget-object p1, v4, v3

    check-cast p1, [I

    iput-object p1, p0, Lk/g;->b:[I

    aput-object v1, v4, v3

    aput-object v1, v4, v2

    sget p1, Lk/g;->f:I

    sub-int/2addr p1, v3

    sput p1, Lk/g;->f:I

    monitor-exit v0

    return-void

    :cond_4f
    monitor-exit v0

    goto/32 :goto_56

    :catchall_53
    move-exception p1

    monitor-exit v0
    :try_end_55
    .catchall {:try_start_32 .. :try_end_55} :catchall_53

    throw p1

    :cond_56
    :goto_56
    new-array v0, p1, [I

    iput-object v0, p0, Lk/g;->b:[I

    shl-int/2addr p1, v3

    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    return-void
.end method

.method private static b([III)I
    .registers 3

    :try_start_0
    invoke-static {p0, p1, p2}, Lk/c;->a([III)I

    move-result p0
    :try_end_4
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_4} :catch_5

    return p0

    :catch_5
    new-instance p0, Ljava/util/ConcurrentModificationException;

    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p0
.end method

.method private static d([I[Ljava/lang/Object;I)V
    .registers 11

    const-class v0, Lk/g;

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v6, 0x1

    const/16 v7, 0x8

    if-ne v1, v7, :cond_32

    monitor-enter v0

    :try_start_e
    sget v1, Lk/g;->h:I

    if-ge v1, v5, :cond_2b

    sget-object v1, Lk/g;->g:[Ljava/lang/Object;

    aput-object v1, p1, v4

    aput-object p0, p1, v6

    shl-int/lit8 p0, p2, 0x1

    sub-int/2addr p0, v6

    :goto_1b
    if-lt p0, v3, :cond_24

    aput-object v2, p1, p0

    add-int/lit8 p0, p0, -0x1

    goto/32 :goto_1b

    :cond_24
    sput-object p1, Lk/g;->g:[Ljava/lang/Object;

    sget p0, Lk/g;->h:I

    add-int/2addr p0, v6

    sput p0, Lk/g;->h:I

    :cond_2b
    monitor-exit v0

    goto/32 :goto_5b

    :catchall_2f
    move-exception p0

    monitor-exit v0
    :try_end_31
    .catchall {:try_start_e .. :try_end_31} :catchall_2f

    throw p0

    :cond_32
    array-length v1, p0

    const/4 v7, 0x4

    if-ne v1, v7, :cond_5b

    monitor-enter v0

    :try_start_37
    sget v1, Lk/g;->f:I

    if-ge v1, v5, :cond_54

    sget-object v1, Lk/g;->e:[Ljava/lang/Object;

    aput-object v1, p1, v4

    aput-object p0, p1, v6

    shl-int/lit8 p0, p2, 0x1

    sub-int/2addr p0, v6

    :goto_44
    if-lt p0, v3, :cond_4d

    aput-object v2, p1, p0

    add-int/lit8 p0, p0, -0x1

    goto/32 :goto_44

    :cond_4d
    sput-object p1, Lk/g;->e:[Ljava/lang/Object;

    sget p0, Lk/g;->f:I

    add-int/2addr p0, v6

    sput p0, Lk/g;->f:I

    :cond_54
    monitor-exit v0

    goto/32 :goto_5b

    :catchall_58
    move-exception p0

    monitor-exit v0
    :try_end_5a
    .catchall {:try_start_37 .. :try_end_5a} :catchall_58

    throw p0

    :cond_5b
    :goto_5b
    return-void
.end method


# virtual methods
.method public c(I)V
    .registers 7

    iget v0, p0, Lk/g;->d:I

    iget-object v1, p0, Lk/g;->b:[I

    array-length v2, v1

    if-ge v2, p1, :cond_20

    iget-object v2, p0, Lk/g;->c:[Ljava/lang/Object;

    invoke-direct {p0, p1}, Lk/g;->a(I)V

    iget p1, p0, Lk/g;->d:I

    if-lez p1, :cond_1d

    iget-object p1, p0, Lk/g;->b:[I

    const/4 v3, 0x0

    invoke-static {v1, v3, p1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v4, v0, 0x1

    invoke-static {v2, v3, p1, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_1d
    invoke-static {v1, v2, v0}, Lk/g;->d([I[Ljava/lang/Object;I)V

    :cond_20
    iget p1, p0, Lk/g;->d:I

    if-ne p1, v0, :cond_25

    return-void

    :cond_25
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1
.end method

.method public clear()V
    .registers 5

    iget v0, p0, Lk/g;->d:I

    if-lez v0, :cond_16

    iget-object v1, p0, Lk/g;->b:[I

    iget-object v2, p0, Lk/g;->c:[Ljava/lang/Object;

    sget-object v3, Lk/c;->a:[I

    iput-object v3, p0, Lk/g;->b:[I

    sget-object v3, Lk/c;->c:[Ljava/lang/Object;

    iput-object v3, p0, Lk/g;->c:[Ljava/lang/Object;

    const/4 v3, 0x0

    iput v3, p0, Lk/g;->d:I

    invoke-static {v1, v2, v0}, Lk/g;->d([I[Ljava/lang/Object;I)V

    :cond_16
    iget v0, p0, Lk/g;->d:I

    if-gtz v0, :cond_1b

    return-void

    :cond_1b
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .registers 2

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_a

    const/4 p1, 0x1

    goto/32 :goto_b

    :cond_a
    const/4 p1, 0x0

    :goto_b
    return p1
.end method

.method public containsValue(Ljava/lang/Object;)Z
    .registers 2

    invoke-virtual {p0, p1}, Lk/g;->h(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_a

    const/4 p1, 0x1

    goto/32 :goto_b

    :cond_a
    const/4 p1, 0x0

    :goto_b
    return p1
.end method

.method e(Ljava/lang/Object;I)I
    .registers 8

    iget v0, p0, Lk/g;->d:I

    if-nez v0, :cond_6

    const/4 p1, -0x1

    return p1

    :cond_6
    iget-object v1, p0, Lk/g;->b:[I

    invoke-static {v1, v0, p2}, Lk/g;->b([III)I

    move-result v1

    if-gez v1, :cond_f

    return v1

    :cond_f
    iget-object v2, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v3, v1, 0x1

    aget-object v2, v2, v3

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1c

    return v1

    :cond_1c
    add-int/lit8 v2, v1, 0x1

    :goto_1e
    if-ge v2, v0, :cond_38

    iget-object v3, p0, Lk/g;->b:[I

    aget v3, v3, v2

    if-ne v3, p2, :cond_38

    iget-object v3, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v4, v2, 0x1

    aget-object v3, v3, v4

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_33

    return v2

    :cond_33
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_1e

    :cond_38
    add-int/lit8 v1, v1, -0x1

    :goto_3a
    if-ltz v1, :cond_54

    iget-object v0, p0, Lk/g;->b:[I

    aget v0, v0, v1

    if-ne v0, p2, :cond_54

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v3, v1, 0x1

    aget-object v0, v0, v3

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4f

    return v1

    :cond_4f
    add-int/lit8 v1, v1, -0x1

    goto/32 :goto_3a

    :cond_54
    not-int p1, v2

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 8

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    :cond_4
    instance-of v1, p1, Lk/g;

    const/4 v2, 0x0

    if-eqz v1, :cond_40

    check-cast p1, Lk/g;

    invoke-virtual {p0}, Lk/g;->size()I

    move-result v1

    invoke-virtual {p1}, Lk/g;->size()I

    move-result v3

    if-eq v1, v3, :cond_16

    return v2

    :cond_16
    move v1, v2

    :goto_17
    :try_start_17
    iget v3, p0, Lk/g;->d:I

    if-ge v1, v3, :cond_3e

    invoke-virtual {p0, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {p1, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_32

    if-nez v5, :cond_31

    invoke-virtual {p1, v3}, Lk/g;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_39

    :cond_31
    return v2

    :cond_32
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_36
    .catch Ljava/lang/NullPointerException; {:try_start_17 .. :try_end_36} :catch_3f
    .catch Ljava/lang/ClassCastException; {:try_start_17 .. :try_end_36} :catch_3f

    if-nez v3, :cond_39

    return v2

    :cond_39
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_17

    :cond_3e
    return v0

    :catch_3f
    return v2

    :cond_40
    instance-of v1, p1, Ljava/util/Map;

    if-eqz v1, :cond_7a

    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0}, Lk/g;->size()I

    move-result v1

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v3

    if-eq v1, v3, :cond_51

    return v2

    :cond_51
    move v1, v2

    :goto_52
    :try_start_52
    iget v3, p0, Lk/g;->d:I

    if-ge v1, v3, :cond_79

    invoke-virtual {p0, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_6d

    if-nez v5, :cond_6c

    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_74

    :cond_6c
    return v2

    :cond_6d
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_71
    .catch Ljava/lang/NullPointerException; {:try_start_52 .. :try_end_71} :catch_7a
    .catch Ljava/lang/ClassCastException; {:try_start_52 .. :try_end_71} :catch_7a

    if-nez v3, :cond_74

    return v2

    :cond_74
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_52

    :cond_79
    return v0

    :catch_7a
    :cond_7a
    return v2
.end method

.method public f(Ljava/lang/Object;)I
    .registers 3

    if-nez p1, :cond_9

    invoke-virtual {p0}, Lk/g;->g()I

    move-result p1

    goto/32 :goto_11

    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lk/g;->e(Ljava/lang/Object;I)I

    move-result p1

    :goto_11
    return p1
.end method

.method g()I
    .registers 6

    iget v0, p0, Lk/g;->d:I

    if-nez v0, :cond_6

    const/4 v0, -0x1

    return v0

    :cond_6
    iget-object v1, p0, Lk/g;->b:[I

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, Lk/g;->b([III)I

    move-result v1

    if-gez v1, :cond_10

    return v1

    :cond_10
    iget-object v2, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v3, v1, 0x1

    aget-object v2, v2, v3

    if-nez v2, :cond_19

    return v1

    :cond_19
    add-int/lit8 v2, v1, 0x1

    :goto_1b
    if-ge v2, v0, :cond_31

    iget-object v3, p0, Lk/g;->b:[I

    aget v3, v3, v2

    if-nez v3, :cond_31

    iget-object v3, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v4, v2, 0x1

    aget-object v3, v3, v4

    if-nez v3, :cond_2c

    return v2

    :cond_2c
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_1b

    :cond_31
    add-int/lit8 v1, v1, -0x1

    :goto_33
    if-ltz v1, :cond_49

    iget-object v0, p0, Lk/g;->b:[I

    aget v0, v0, v1

    if-nez v0, :cond_49

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v3, v1, 0x1

    aget-object v0, v0, v3

    if-nez v0, :cond_44

    return v1

    :cond_44
    add-int/lit8 v1, v1, -0x1

    goto/32 :goto_33

    :cond_49
    not-int v0, v2

    return v0
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lk/g;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "TV;)TV;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_e

    iget-object p2, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 p1, p1, 0x1

    add-int/lit8 p1, p1, 0x1

    aget-object p2, p2, p1

    :cond_e
    return-object p2
.end method

.method h(Ljava/lang/Object;)I
    .registers 7

    iget v0, p0, Lk/g;->d:I

    mul-int/lit8 v0, v0, 0x2

    iget-object v1, p0, Lk/g;->c:[Ljava/lang/Object;

    const/4 v2, 0x1

    if-nez p1, :cond_17

    move p1, v2

    :goto_a
    if-ge p1, v0, :cond_2a

    aget-object v3, v1, p1

    if-nez v3, :cond_12

    shr-int/2addr p1, v2

    return p1

    :cond_12
    add-int/lit8 p1, p1, 0x2

    goto/32 :goto_a

    :cond_17
    move v3, v2

    :goto_18
    if-ge v3, v0, :cond_2a

    aget-object v4, v1, v3

    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_25

    shr-int/lit8 p1, v3, 0x1

    return p1

    :cond_25
    add-int/lit8 v3, v3, 0x2

    goto/32 :goto_18

    :cond_2a
    const/4 p1, -0x1

    return p1
.end method

.method public hashCode()I
    .registers 10

    iget-object v0, p0, Lk/g;->b:[I

    iget-object v1, p0, Lk/g;->c:[Ljava/lang/Object;

    iget v2, p0, Lk/g;->d:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    move v5, v4

    move v6, v5

    :goto_a
    if-ge v5, v2, :cond_23

    aget-object v7, v1, v3

    aget v8, v0, v5

    if-nez v7, :cond_16

    move v7, v4

    goto/32 :goto_1a

    :cond_16
    invoke-virtual {v7}, Ljava/lang/Object;->hashCode()I

    move-result v7

    :goto_1a
    xor-int/2addr v7, v8

    add-int/2addr v6, v7

    add-int/lit8 v5, v5, 0x1

    add-int/lit8 v3, v3, 0x2

    goto/32 :goto_a

    :cond_23
    return v6
.end method

.method public i(I)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TK;"
        }
    .end annotation

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 p1, p1, 0x1

    aget-object p1, v0, p1

    return-object p1
.end method

.method public isEmpty()Z
    .registers 2

    iget v0, p0, Lk/g;->d:I

    if-gtz v0, :cond_8

    const/4 v0, 0x1

    goto/32 :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    return v0
.end method

.method public j(Lk/g;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/g<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    iget v0, p1, Lk/g;->d:I

    iget v1, p0, Lk/g;->d:I

    add-int/2addr v1, v0

    invoke-virtual {p0, v1}, Lk/g;->c(I)V

    iget v1, p0, Lk/g;->d:I

    const/4 v2, 0x0

    if-nez v1, :cond_24

    if-lez v0, :cond_36

    iget-object v1, p1, Lk/g;->b:[I

    iget-object v3, p0, Lk/g;->b:[I

    invoke-static {v1, v2, v3, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, p1, Lk/g;->c:[Ljava/lang/Object;

    iget-object v1, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v3, v0, 0x1

    invoke-static {p1, v2, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v0, p0, Lk/g;->d:I

    goto/32 :goto_36

    :cond_24
    :goto_24
    if-ge v2, v0, :cond_36

    invoke-virtual {p1, v2}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v2}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v1, v3}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_24

    :cond_36
    :goto_36
    return-void
.end method

.method public k(I)Ljava/lang/Object;
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v1, p1, 0x1

    add-int/lit8 v2, v1, 0x1

    aget-object v2, v0, v2

    iget v3, p0, Lk/g;->d:I

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-gt v3, v5, :cond_1e

    iget-object p1, p0, Lk/g;->b:[I

    invoke-static {p1, v0, v3}, Lk/g;->d([I[Ljava/lang/Object;I)V

    sget-object p1, Lk/c;->a:[I

    iput-object p1, p0, Lk/g;->b:[I

    sget-object p1, Lk/c;->c:[Ljava/lang/Object;

    iput-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    goto/32 :goto_7d

    :cond_1e
    add-int/lit8 v6, v3, -0x1

    iget-object v7, p0, Lk/g;->b:[I

    array-length v8, v7

    const/16 v9, 0x8

    if-le v8, v9, :cond_62

    array-length v8, v7

    div-int/lit8 v8, v8, 0x3

    if-ge v3, v8, :cond_62

    if-le v3, v9, :cond_32

    shr-int/lit8 v8, v3, 0x1

    add-int v9, v3, v8

    :cond_32
    invoke-direct {p0, v9}, Lk/g;->a(I)V

    iget v8, p0, Lk/g;->d:I

    if-ne v3, v8, :cond_5c

    if-lez p1, :cond_45

    iget-object v8, p0, Lk/g;->b:[I

    invoke-static {v7, v4, v8, v4, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v8, p0, Lk/g;->c:[Ljava/lang/Object;

    invoke-static {v0, v4, v8, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_45
    if-ge p1, v6, :cond_7c

    add-int/lit8 v4, p1, 0x1

    iget-object v8, p0, Lk/g;->b:[I

    sub-int v9, v6, p1

    invoke-static {v7, v4, v8, p1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    shl-int/lit8 p1, v4, 0x1

    iget-object v4, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v5, v9, 0x1

    invoke-static {v0, p1, v4, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto/32 :goto_7c

    :cond_5c
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1

    :cond_62
    if-ge p1, v6, :cond_72

    add-int/lit8 v0, p1, 0x1

    sub-int v4, v6, p1

    invoke-static {v7, v0, v7, p1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/2addr v0, v5

    shl-int/2addr v4, v5

    invoke-static {p1, v0, p1, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_72
    iget-object p1, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v0, v6, 0x1

    const/4 v1, 0x0

    aput-object v1, p1, v0

    add-int/2addr v0, v5

    aput-object v1, p1, v0

    :cond_7c
    :goto_7c
    move v4, v6

    :goto_7d
    iget p1, p0, Lk/g;->d:I

    if-ne v3, p1, :cond_84

    iput v4, p0, Lk/g;->d:I

    return-object v2

    :cond_84
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1
.end method

.method public l(ILjava/lang/Object;)Ljava/lang/Object;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)TV;"
        }
    .end annotation

    shl-int/lit8 p1, p1, 0x1

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    aget-object v1, v0, p1

    aput-object p2, v0, p1

    return-object v1
.end method

.method public m(I)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 p1, p1, 0x1

    add-int/lit8 p1, p1, 0x1

    aget-object p1, v0, p1

    return-object p1
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    iget v0, p0, Lk/g;->d:I

    const/4 v1, 0x0

    if-nez p1, :cond_d

    invoke-virtual {p0}, Lk/g;->g()I

    move-result v2

    move v3, v1

    goto/32 :goto_18

    :cond_d
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    invoke-virtual {p0, p1, v2}, Lk/g;->e(Ljava/lang/Object;I)I

    move-result v3

    move v8, v3

    move v3, v2

    move v2, v8

    :goto_18
    if-ltz v2, :cond_25

    shl-int/lit8 p1, v2, 0x1

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    aget-object v1, v0, p1

    aput-object p2, v0, p1

    return-object v1

    :cond_25
    not-int v2, v2

    iget-object v4, p0, Lk/g;->b:[I

    array-length v5, v4

    if-lt v0, v5, :cond_5d

    const/4 v5, 0x4

    const/16 v6, 0x8

    if-lt v0, v6, :cond_36

    shr-int/lit8 v5, v0, 0x1

    add-int/2addr v5, v0

    goto/32 :goto_39

    :cond_36
    if-lt v0, v5, :cond_39

    move v5, v6

    :cond_39
    :goto_39
    iget-object v6, p0, Lk/g;->c:[Ljava/lang/Object;

    invoke-direct {p0, v5}, Lk/g;->a(I)V

    iget v5, p0, Lk/g;->d:I

    if-ne v0, v5, :cond_57

    iget-object v5, p0, Lk/g;->b:[I

    array-length v7, v5

    if-lez v7, :cond_51

    array-length v7, v4

    invoke-static {v4, v1, v5, v1, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v5, p0, Lk/g;->c:[Ljava/lang/Object;

    array-length v7, v6

    invoke-static {v6, v1, v5, v1, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_51
    invoke-static {v4, v6, v0}, Lk/g;->d([I[Ljava/lang/Object;I)V

    goto/32 :goto_5d

    :cond_57
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1

    :cond_5d
    :goto_5d
    if-ge v2, v0, :cond_76

    iget-object v1, p0, Lk/g;->b:[I

    add-int/lit8 v4, v2, 0x1

    sub-int v5, v0, v2

    invoke-static {v1, v2, v1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v5, v2, 0x1

    shl-int/lit8 v4, v4, 0x1

    iget v6, p0, Lk/g;->d:I

    sub-int/2addr v6, v2

    shl-int/lit8 v6, v6, 0x1

    invoke-static {v1, v5, v1, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_76
    iget v1, p0, Lk/g;->d:I

    if-ne v0, v1, :cond_91

    iget-object v0, p0, Lk/g;->b:[I

    array-length v4, v0

    if-ge v2, v4, :cond_91

    aput v3, v0, v2

    iget-object v0, p0, Lk/g;->c:[Ljava/lang/Object;

    shl-int/lit8 v2, v2, 0x1

    aput-object p1, v0, v2

    add-int/lit8 v2, v2, 0x1

    aput-object p2, v0, v2

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lk/g;->d:I

    const/4 p1, 0x0

    return-object p1

    :cond_91
    new-instance p1, Ljava/util/ConcurrentModificationException;

    invoke-direct {p1}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p1
.end method

.method public putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_a

    invoke-virtual {p0, p1, p2}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :cond_a
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_b

    invoke-virtual {p0, p1}, Lk/g;->k(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_b
    const/4 p1, 0x0

    return-object p1
.end method

.method public remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .registers 4

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_19

    invoke-virtual {p0, p1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v0

    if-eq p2, v0, :cond_14

    if-eqz p2, :cond_19

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_19

    :cond_14
    invoke-virtual {p0, p1}, Lk/g;->k(I)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1

    :cond_19
    const/4 p1, 0x0

    return p1
.end method

.method public replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_b

    invoke-virtual {p0, p1, p2}, Lk/g;->l(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_b
    const/4 p1, 0x0

    return-object p1
.end method

.method public replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;TV;)Z"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk/g;->f(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_19

    invoke-virtual {p0, p1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, p2, :cond_14

    if-eqz p2, :cond_19

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_19

    :cond_14
    invoke-virtual {p0, p1, p3}, Lk/g;->l(ILjava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1

    :cond_19
    const/4 p1, 0x0

    return p1
.end method

.method public size()I
    .registers 2

    iget v0, p0, Lk/g;->d:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    invoke-virtual {p0}, Lk/g;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    const-string/jumbo v0, "{}"

    return-object v0

    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    iget v1, p0, Lk/g;->d:I

    mul-int/lit8 v1, v1, 0x1c

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    :goto_19
    iget v2, p0, Lk/g;->d:I

    if-ge v1, v2, :cond_50

    if-lez v1, :cond_25

    const-string/jumbo v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_25
    invoke-virtual {p0, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v2

    const-string/jumbo v3, "(this Map)"

    if-eq v2, p0, :cond_34

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto/32 :goto_37

    :cond_34
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_37
    const/16 v2, 0x3d

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, p0, :cond_48

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto/32 :goto_4b

    :cond_48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_4b
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_19

    :cond_50
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
