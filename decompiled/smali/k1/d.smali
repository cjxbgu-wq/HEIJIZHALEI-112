.class public final Lk1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final b:[Ljava/lang/String;

.field static final c:[[I

.field private static final d:[[I

.field static final e:[[I


# instance fields
.field private final a:[B


# direct methods
.method static constructor <clinit>()V
    .registers 12

    const-class v0, I

    const-string/jumbo v1, "UPPER"

    const-string/jumbo v2, "LOWER"

    const-string/jumbo v3, "DIGIT"

    const-string/jumbo v4, "MIXED"

    const-string/jumbo v5, "PUNCT"

    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lk1/d;->b:[Ljava/lang/String;

    const/4 v1, 0x5

    new-array v2, v1, [[I

    new-array v3, v1, [I

    fill-array-data v3, :array_11c

    const/4 v4, 0x0

    aput-object v3, v2, v4

    new-array v3, v1, [I

    fill-array-data v3, :array_12a

    const/4 v5, 0x1

    aput-object v3, v2, v5

    new-array v3, v1, [I

    fill-array-data v3, :array_138

    const/4 v6, 0x2

    aput-object v3, v2, v6

    new-array v3, v1, [I

    fill-array-data v3, :array_146

    const/4 v7, 0x3

    aput-object v3, v2, v7

    new-array v1, v1, [I

    fill-array-data v1, :array_154

    const/4 v3, 0x4

    aput-object v1, v2, v3

    sput-object v2, Lk1/d;->c:[[I

    new-array v1, v6, [I

    fill-array-data v1, :array_162

    invoke-static {v0, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [[I

    sput-object v1, Lk1/d;->d:[[I

    aget-object v1, v1, v4

    const/16 v2, 0x20

    aput v5, v1, v2

    const/16 v1, 0x41

    :goto_59
    const/16 v8, 0x5a

    if-gt v1, v8, :cond_6b

    sget-object v8, Lk1/d;->d:[[I

    aget-object v8, v8, v4

    add-int/lit8 v9, v1, -0x41

    add-int/2addr v9, v6

    aput v9, v8, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_59

    :cond_6b
    sget-object v1, Lk1/d;->d:[[I

    aget-object v1, v1, v5

    aput v5, v1, v2

    const/16 v1, 0x61

    :goto_73
    const/16 v8, 0x7a

    if-gt v1, v8, :cond_85

    sget-object v8, Lk1/d;->d:[[I

    aget-object v8, v8, v5

    add-int/lit8 v9, v1, -0x61

    add-int/2addr v9, v6

    aput v9, v8, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_73

    :cond_85
    sget-object v1, Lk1/d;->d:[[I

    aget-object v1, v1, v6

    aput v5, v1, v2

    const/16 v1, 0x30

    :goto_8d
    const/16 v2, 0x39

    if-gt v1, v2, :cond_9f

    sget-object v2, Lk1/d;->d:[[I

    aget-object v2, v2, v6

    add-int/lit8 v8, v1, -0x30

    add-int/2addr v8, v6

    aput v8, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_8d

    :cond_9f
    sget-object v1, Lk1/d;->d:[[I

    aget-object v2, v1, v6

    const/16 v8, 0x2c

    const/16 v9, 0xc

    aput v9, v2, v8

    aget-object v1, v1, v6

    const/16 v2, 0x2e

    const/16 v8, 0xd

    aput v8, v1, v2

    const/16 v1, 0x1c

    new-array v2, v1, [I

    fill-array-data v2, :array_16a

    move v8, v4

    :goto_b9
    if-ge v8, v1, :cond_c8

    sget-object v9, Lk1/d;->d:[[I

    aget-object v9, v9, v7

    aget v10, v2, v8

    aput v8, v9, v10

    add-int/lit8 v8, v8, 0x1

    goto/32 :goto_b9

    :cond_c8
    const/16 v2, 0x1f

    new-array v8, v2, [I

    fill-array-data v8, :array_1a6

    move v9, v4

    :goto_d0
    if-ge v9, v2, :cond_e3

    aget v10, v8, v9

    if-lez v10, :cond_de

    sget-object v10, Lk1/d;->d:[[I

    aget-object v10, v10, v3

    aget v11, v8, v9

    aput v9, v10, v11

    :cond_de
    add-int/lit8 v9, v9, 0x1

    goto/32 :goto_d0

    :cond_e3
    new-array v2, v6, [I

    fill-array-data v2, :array_1e8

    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [[I

    sput-object v0, Lk1/d;->e:[[I

    array-length v2, v0

    move v8, v4

    :goto_f2
    if-ge v8, v2, :cond_ff

    aget-object v9, v0, v8

    const/4 v10, -0x1

    invoke-static {v9, v10}, Ljava/util/Arrays;->fill([II)V

    add-int/lit8 v8, v8, 0x1

    goto/32 :goto_f2

    :cond_ff
    sget-object v0, Lk1/d;->e:[[I

    aget-object v2, v0, v4

    aput v4, v2, v3

    aget-object v2, v0, v5

    aput v4, v2, v3

    aget-object v2, v0, v5

    aput v1, v2, v4

    aget-object v1, v0, v7

    aput v4, v1, v3

    aget-object v1, v0, v6

    aput v4, v1, v3

    aget-object v0, v0, v6

    const/16 v1, 0xf

    aput v1, v0, v4

    return-void

    :array_11c
    .array-data 4
        0x0
        0x5001c
        0x5001e
        0x5001d
        0xa03be
    .end array-data

    :array_12a
    .array-data 4
        0x901ee
        0x0
        0x5001e
        0x5001d
        0xa03be
    .end array-data

    :array_138
    .array-data 4
        0x4000e
        0x901dc
        0x0
        0x901dd
        0xe3bbe
    .end array-data

    :array_146
    .array-data 4
        0x5001d
        0x5001c
        0xa03be
        0x0
        0x5001e
    .end array-data

    :array_154
    .array-data 4
        0x5001f
        0xa03fc
        0xa03fe
        0xa03fd
        0x0
    .end array-data

    :array_162
    .array-data 4
        0x5
        0x100
    .end array-data

    :array_16a
    .array-data 4
        0x0
        0x20
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x40
        0x5c
        0x5e
        0x5f
        0x60
        0x7c
        0x7e
        0x7f
    .end array-data

    :array_1a6
    .array-data 4
        0x0
        0xd
        0x0
        0x0
        0x0
        0x0
        0x21
        0x27
        0x23
        0x24
        0x25
        0x26
        0x27
        0x28
        0x29
        0x2a
        0x2b
        0x2c
        0x2d
        0x2e
        0x2f
        0x3a
        0x3b
        0x3c
        0x3d
        0x3e
        0x3f
        0x5b
        0x5d
        0x7b
        0x7d
    .end array-data

    :array_1e8
    .array-data 4
        0x6
        0x6
    .end array-data
.end method

.method public constructor <init>([B)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/d;->a:[B

    return-void
.end method

.method private static b(Ljava/lang/Iterable;)Ljava/util/Collection;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lk1/f;",
            ">;)",
            "Ljava/util/Collection<",
            "Lk1/f;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_9
    :goto_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_44

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk1/f;

    const/4 v2, 0x1

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1a
    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk1/f;

    invoke-virtual {v4, v1}, Lk1/f;->g(Lk1/f;)Z

    move-result v5

    if-eqz v5, :cond_30

    const/4 v2, 0x0

    goto/32 :goto_3c

    :cond_30
    invoke-virtual {v1, v4}, Lk1/f;->g(Lk1/f;)Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    goto/32 :goto_1a

    :cond_3c
    :goto_3c
    if-eqz v2, :cond_9

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto/32 :goto_9

    :cond_44
    return-object v0
.end method

.method private c(Lk1/f;ILjava/util/Collection;)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk1/f;",
            "I",
            "Ljava/util/Collection<",
            "Lk1/f;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lk1/d;->a:[B

    aget-byte v0, v0, p2

    and-int/lit16 v0, v0, 0xff

    int-to-char v0, v0

    sget-object v1, Lk1/d;->d:[[I

    invoke-virtual {p1}, Lk1/f;->f()I

    move-result v2

    aget-object v1, v1, v2

    aget v1, v1, v0

    const/4 v2, 0x0

    if-lez v1, :cond_18

    const/4 v1, 0x1

    goto/32 :goto_19

    :cond_18
    move v1, v2

    :goto_19
    const/4 v3, 0x0

    :goto_1a
    const/4 v4, 0x4

    if-gt v2, v4, :cond_57

    sget-object v4, Lk1/d;->d:[[I

    aget-object v4, v4, v2

    aget v4, v4, v0

    if-lez v4, :cond_52

    if-nez v3, :cond_2b

    invoke-virtual {p1, p2}, Lk1/f;->c(I)Lk1/f;

    move-result-object v3

    :cond_2b
    if-eqz v1, :cond_36

    invoke-virtual {p1}, Lk1/f;->f()I

    move-result v5

    if-eq v2, v5, :cond_36

    const/4 v5, 0x2

    if-ne v2, v5, :cond_3d

    :cond_36
    invoke-virtual {v3, v2, v4}, Lk1/f;->h(II)Lk1/f;

    move-result-object v5

    invoke-interface {p3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_3d
    if-nez v1, :cond_52

    sget-object v5, Lk1/d;->e:[[I

    invoke-virtual {p1}, Lk1/f;->f()I

    move-result v6

    aget-object v5, v5, v6

    aget v5, v5, v2

    if-ltz v5, :cond_52

    invoke-virtual {v3, v2, v4}, Lk1/f;->i(II)Lk1/f;

    move-result-object v4

    invoke-interface {p3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_52
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_1a

    :cond_57
    invoke-virtual {p1}, Lk1/f;->d()I

    move-result v1

    if-gtz v1, :cond_69

    sget-object v1, Lk1/d;->d:[[I

    invoke-virtual {p1}, Lk1/f;->f()I

    move-result v2

    aget-object v1, v1, v2

    aget v0, v1, v0

    if-nez v0, :cond_70

    :cond_69
    invoke-virtual {p1, p2}, Lk1/f;->a(I)Lk1/f;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_70
    return-void
.end method

.method private static d(Lk1/f;IILjava/util/Collection;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk1/f;",
            "II",
            "Ljava/util/Collection<",
            "Lk1/f;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p0, p1}, Lk1/f;->c(I)Lk1/f;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {v0, v1, p2}, Lk1/f;->h(II)Lk1/f;

    move-result-object v2

    invoke-interface {p3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lk1/f;->f()I

    move-result v2

    if-eq v2, v1, :cond_19

    invoke-virtual {v0, v1, p2}, Lk1/f;->i(II)Lk1/f;

    move-result-object v2

    invoke-interface {p3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_19
    const/4 v2, 0x3

    const/4 v3, 0x1

    if-eq p2, v2, :cond_1f

    if-ne p2, v1, :cond_2d

    :cond_1f
    rsub-int/lit8 p2, p2, 0x10

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p2}, Lk1/f;->h(II)Lk1/f;

    move-result-object p2

    invoke-virtual {p2, v1, v3}, Lk1/f;->h(II)Lk1/f;

    move-result-object p2

    invoke-interface {p3, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2d
    invoke-virtual {p0}, Lk1/f;->d()I

    move-result p2

    if-lez p2, :cond_3f

    invoke-virtual {p0, p1}, Lk1/f;->a(I)Lk1/f;

    move-result-object p0

    add-int/2addr p1, v3

    invoke-virtual {p0, p1}, Lk1/f;->a(I)Lk1/f;

    move-result-object p0

    invoke-interface {p3, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_3f
    return-void
.end method

.method private e(Ljava/lang/Iterable;I)Ljava/util/Collection;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lk1/f;",
            ">;I)",
            "Ljava/util/Collection<",
            "Lk1/f;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk1/f;

    invoke-direct {p0, v1, p2, v0}, Lk1/d;->c(Lk1/f;ILjava/util/Collection;)V

    goto/32 :goto_9

    :cond_1b
    invoke-static {v0}, Lk1/d;->b(Ljava/lang/Iterable;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method private static f(Ljava/lang/Iterable;II)Ljava/util/Collection;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lk1/f;",
            ">;II)",
            "Ljava/util/Collection<",
            "Lk1/f;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk1/f;

    invoke-static {v1, p1, p2, v0}, Lk1/d;->d(Lk1/f;IILjava/util/Collection;)V

    goto/32 :goto_9

    :cond_1b
    invoke-static {v0}, Lk1/d;->b(Ljava/lang/Iterable;)Ljava/util/Collection;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a()Ln1/a;
    .registers 9

    sget-object v0, Lk1/f;->e:Lk1/f;

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_8
    iget-object v3, p0, Lk1/d;->a:[B

    array-length v4, v3

    if-ge v2, v4, :cond_5a

    add-int/lit8 v4, v2, 0x1

    array-length v5, v3

    if-ge v4, v5, :cond_17

    aget-byte v5, v3, v4

    goto/32 :goto_18

    :cond_17
    move v5, v1

    :goto_18
    aget-byte v3, v3, v2

    const/16 v6, 0xd

    if-eq v3, v6, :cond_42

    const/16 v6, 0x2c

    const/16 v7, 0x20

    if-eq v3, v6, :cond_3c

    const/16 v6, 0x2e

    if-eq v3, v6, :cond_36

    const/16 v6, 0x3a

    if-eq v3, v6, :cond_30

    :cond_2c
    move v3, v1

    goto/32 :goto_47

    :cond_30
    if-ne v5, v7, :cond_2c

    const/4 v3, 0x5

    goto/32 :goto_47

    :cond_36
    if-ne v5, v7, :cond_2c

    const/4 v3, 0x3

    goto/32 :goto_47

    :cond_3c
    if-ne v5, v7, :cond_2c

    const/4 v3, 0x4

    goto/32 :goto_47

    :cond_42
    const/16 v3, 0xa

    if-ne v5, v3, :cond_2c

    const/4 v3, 0x2

    :goto_47
    if-lez v3, :cond_51

    invoke-static {v0, v2, v3}, Lk1/d;->f(Ljava/lang/Iterable;II)Ljava/util/Collection;

    move-result-object v0

    move v2, v4

    goto/32 :goto_55

    :cond_51
    invoke-direct {p0, v0, v2}, Lk1/d;->e(Ljava/lang/Iterable;I)Ljava/util/Collection;

    move-result-object v0

    :goto_55
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_8

    :cond_5a
    new-instance v1, Lk1/d$a;

    invoke-direct {v1, p0}, Lk1/d$a;-><init>(Lk1/d;)V

    invoke-static {v0, v1}, Ljava/util/Collections;->min(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk1/f;

    iget-object v1, p0, Lk1/d;->a:[B

    invoke-virtual {v0, v1}, Lk1/f;->j([B)Ln1/a;

    move-result-object v0

    return-object v0
.end method
