.class Lj3/v;
.super Lj3/u;
.source "SourceFile"


# direct methods
.method public static final A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z
    .registers 14

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "other"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Ljava/lang/String;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_23

    move-object v4, p1

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x0

    const/4 v7, 0x2

    const/4 v8, 0x0

    move-object v3, p0

    move v6, p2

    invoke-static/range {v3 .. v8}, Lj3/l;->N(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I

    move-result p0

    if-ltz p0, :cond_38

    goto/32 :goto_39

    :cond_23
    const/4 v5, 0x0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v6

    const/4 v8, 0x0

    const/16 v9, 0x10

    const/4 v10, 0x0

    move-object v3, p0

    move-object v4, p1

    move v7, p2

    invoke-static/range {v3 .. v10}, Lj3/v;->L(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZILjava/lang/Object;)I

    move-result p0

    if-ltz p0, :cond_38

    goto/32 :goto_39

    :cond_38
    move v1, v2

    :goto_39
    return v1
.end method

.method public static synthetic B(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    .registers 5

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_5

    const/4 p2, 0x0

    :cond_5
    invoke-static {p0, p1, p2}, Lj3/v;->z(Ljava/lang/CharSequence;CZ)Z

    move-result p0

    return p0
.end method

.method public static synthetic C(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    .registers 5

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_5

    const/4 p2, 0x0

    :cond_5
    invoke-static {p0, p1, p2}, Lj3/v;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    return p0
.end method

.method public static final D(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z
    .registers 11

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "suffix"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_22

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_22

    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_22

    check-cast p0, Ljava/lang/String;

    check-cast p1, Ljava/lang/String;

    const/4 p2, 0x0

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-static {p0, p1, p2, v0, v1}, Lj3/l;->k(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p0

    return p0

    :cond_22
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    sub-int v3, v0, v1

    const/4 v5, 0x0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v6

    move-object v2, p0

    move-object v4, p1

    move v7, p2

    invoke-static/range {v2 .. v7}, Lj3/v;->c0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z

    move-result p0

    return p0
.end method

.method public static synthetic E(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    .registers 5

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_5

    const/4 p2, 0x0

    :cond_5
    invoke-static {p0, p1, p2}, Lj3/v;->D(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    return p0
.end method

.method private static final F(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lu2/g;
    .registers 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;IZZ)",
            "Lu2/g<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p3, :cond_31

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_31

    invoke-static {p1}, Lv2/m;->I(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    if-nez p4, :cond_1f

    invoke-static/range {v1 .. v6}, Lj3/l;->N(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I

    move-result p0

    goto/32 :goto_23

    :cond_1f
    invoke-static/range {v1 .. v6}, Lj3/l;->S(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I

    move-result p0

    :goto_23
    if-gez p0, :cond_28

    goto/32 :goto_30

    :cond_28
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0, p1}, Lu2/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Lu2/g;

    move-result-object v0

    :goto_30
    return-object v0

    :cond_31
    const/4 v1, 0x0

    if-nez p4, :cond_44

    new-instance p4, Lg3/f;

    invoke-static {p2, v1}, Lg3/j;->b(II)I

    move-result p2

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    invoke-direct {p4, p2, v1}, Lg3/f;-><init>(II)V

    goto/32 :goto_50

    :cond_44
    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result p4

    invoke-static {p2, p4}, Lg3/j;->c(II)I

    move-result p2

    invoke-static {p2, v1}, Lg3/j;->f(II)Lg3/d;

    move-result-object p4

    :goto_50
    instance-of p2, p0, Ljava/lang/String;

    if-eqz p2, :cond_a0

    invoke-virtual {p4}, Lg3/d;->a()I

    move-result p2

    invoke-virtual {p4}, Lg3/d;->b()I

    move-result v1

    invoke-virtual {p4}, Lg3/d;->c()I

    move-result p4

    if-lez p4, :cond_64

    if-le p2, v1, :cond_68

    :cond_64
    if-gez p4, :cond_e4

    if-gt v1, p2, :cond_e4

    :cond_68
    :goto_68
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_6c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v2, v9

    check-cast v2, Ljava/lang/String;

    const/4 v3, 0x0

    move-object v4, p0

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    move v5, p2

    move v7, p3

    invoke-static/range {v2 .. v7}, Lj3/l;->n(Ljava/lang/String;ILjava/lang/String;IIZ)Z

    move-result v2

    if-eqz v2, :cond_6c

    goto/32 :goto_8d

    :cond_8c
    move-object v9, v0

    :goto_8d
    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_9a

    :goto_91
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-static {p0, v9}, Lu2/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Lu2/g;

    move-result-object p0

    return-object p0

    :cond_9a
    if-eq p2, v1, :cond_e4

    add-int/2addr p2, p4

    goto/32 :goto_68

    :cond_a0
    invoke-virtual {p4}, Lg3/d;->a()I

    move-result p2

    invoke-virtual {p4}, Lg3/d;->b()I

    move-result v1

    invoke-virtual {p4}, Lg3/d;->c()I

    move-result p4

    if-lez p4, :cond_b0

    if-le p2, v1, :cond_b4

    :cond_b0
    if-gez p4, :cond_e4

    if-gt v1, p2, :cond_e4

    :cond_b4
    :goto_b4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_b8
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_d6

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v2, v9

    check-cast v2, Ljava/lang/String;

    const/4 v3, 0x0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    move-object v4, p0

    move v5, p2

    move v7, p3

    invoke-static/range {v2 .. v7}, Lj3/v;->c0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z

    move-result v2

    if-eqz v2, :cond_b8

    goto/32 :goto_d7

    :cond_d6
    move-object v9, v0

    :goto_d7
    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_de

    goto/32 :goto_91

    :cond_de
    if-eq p2, v1, :cond_e4

    add-int/2addr p2, p4

    goto/32 :goto_b4

    :cond_e4
    return-object v0
.end method

.method public static final G(Ljava/lang/CharSequence;)Lg3/f;
    .registers 3

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lg3/f;

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, Lg3/f;-><init>(II)V

    return-object v0
.end method

.method public static final H(Ljava/lang/CharSequence;)I
    .registers 2

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static final I(Ljava/lang/CharSequence;CIZ)I
    .registers 6

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_18

    instance-of v0, p0, Ljava/lang/String;

    if-nez v0, :cond_f

    goto/32 :goto_18

    :cond_f
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->indexOf(II)I

    move-result p0

    goto/32 :goto_22

    :cond_18
    :goto_18
    const/4 v0, 0x1

    new-array v0, v0, [C

    const/4 v1, 0x0

    aput-char p1, v0, v1

    invoke-static {p0, v0, p2, p3}, Lj3/v;->O(Ljava/lang/CharSequence;[CIZ)I

    move-result p0

    :goto_22
    return p0
.end method

.method public static final J(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I
    .registers 12

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "string"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_1e

    instance-of v0, p0, Ljava/lang/String;

    if-nez v0, :cond_15

    goto/32 :goto_1e

    :cond_15
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result p0

    goto/32 :goto_2e

    :cond_1e
    :goto_1e
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v5, 0x0

    const/16 v6, 0x10

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v4, p3

    invoke-static/range {v0 .. v7}, Lj3/v;->L(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZILjava/lang/Object;)I

    move-result p0

    :goto_2e
    return p0
.end method

.method private static final K(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I
    .registers 12

    const/4 v0, 0x0

    if-nez p5, :cond_17

    new-instance p5, Lg3/f;

    invoke-static {p2, v0}, Lg3/j;->b(II)I

    move-result p2

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-static {p3, v0}, Lg3/j;->c(II)I

    move-result p3

    invoke-direct {p5, p2, p3}, Lg3/f;-><init>(II)V

    goto/32 :goto_27

    :cond_17
    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result p5

    invoke-static {p2, p5}, Lg3/j;->c(II)I

    move-result p2

    invoke-static {p3, v0}, Lg3/j;->b(II)I

    move-result p3

    invoke-static {p2, p3}, Lg3/j;->f(II)Lg3/d;

    move-result-object p5

    :goto_27
    instance-of p2, p0, Ljava/lang/String;

    if-eqz p2, :cond_5d

    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_5d

    invoke-virtual {p5}, Lg3/d;->a()I

    move-result p2

    invoke-virtual {p5}, Lg3/d;->b()I

    move-result p3

    invoke-virtual {p5}, Lg3/d;->c()I

    move-result p5

    if-lez p5, :cond_3f

    if-le p2, p3, :cond_43

    :cond_3f
    if-gez p5, :cond_87

    if-gt p3, p2, :cond_87

    :cond_43
    :goto_43
    move-object v0, p1

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    move-object v2, p0

    check-cast v2, Ljava/lang/String;

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    move v3, p2

    move v5, p4

    invoke-static/range {v0 .. v5}, Lj3/l;->n(Ljava/lang/String;ILjava/lang/String;IIZ)Z

    move-result v0

    if-eqz v0, :cond_57

    return p2

    :cond_57
    if-eq p2, p3, :cond_87

    add-int/2addr p2, p5

    goto/32 :goto_43

    :cond_5d
    invoke-virtual {p5}, Lg3/d;->a()I

    move-result p2

    invoke-virtual {p5}, Lg3/d;->b()I

    move-result p3

    invoke-virtual {p5}, Lg3/d;->c()I

    move-result p5

    if-lez p5, :cond_6d

    if-le p2, p3, :cond_71

    :cond_6d
    if-gez p5, :cond_87

    if-gt p3, p2, :cond_87

    :cond_71
    :goto_71
    const/4 v1, 0x0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    move-object v0, p1

    move-object v2, p0

    move v3, p2

    move v5, p4

    invoke-static/range {v0 .. v5}, Lj3/v;->c0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z

    move-result v0

    if-eqz v0, :cond_81

    return p2

    :cond_81
    if-eq p2, p3, :cond_87

    add-int/2addr p2, p5

    goto/32 :goto_71

    :cond_87
    const/4 p0, -0x1

    return p0
.end method

.method static synthetic L(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZILjava/lang/Object;)I
    .registers 14

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_5

    const/4 p5, 0x0

    :cond_5
    move v5, p5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-static/range {v0 .. v5}, Lj3/v;->K(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I

    move-result p0

    return p0
.end method

.method public static synthetic M(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
    .registers 7

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_b

    move p3, v0

    :cond_b
    invoke-static {p0, p1, p2, p3}, Lj3/v;->I(Ljava/lang/CharSequence;CIZ)I

    move-result p0

    return p0
.end method

.method public static synthetic N(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I
    .registers 7

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_b

    move p3, v0

    :cond_b
    invoke-static {p0, p1, p2, p3}, Lj3/v;->J(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I

    move-result p0

    return p0
.end method

.method public static final O(Ljava/lang/CharSequence;[CIZ)I
    .registers 11

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "chars"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    if-nez p3, :cond_21

    array-length v1, p1

    if-ne v1, v0, :cond_21

    instance-of v1, p0, Ljava/lang/String;

    if-eqz v1, :cond_21

    invoke-static {p1}, Lv2/f;->t([C)C

    move-result p1

    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->indexOf(II)I

    move-result p0

    return p0

    :cond_21
    new-instance v1, Lg3/f;

    const/4 v2, 0x0

    invoke-static {p2, v2}, Lg3/j;->b(II)I

    move-result p2

    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result v3

    invoke-direct {v1, p2, v3}, Lg3/f;-><init>(II)V

    invoke-virtual {v1}, Lg3/d;->d()Lv2/b0;

    move-result-object p2

    :cond_33
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5a

    invoke-virtual {p2}, Lv2/b0;->a()I

    move-result v1

    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    array-length v4, p1

    move v5, v2

    :goto_43
    if-ge v5, v4, :cond_56

    aget-char v6, p1, v5

    invoke-static {v6, v3, p3}, Lj3/c;->d(CCZ)Z

    move-result v6

    if-eqz v6, :cond_51

    move v3, v0

    goto/32 :goto_57

    :cond_51
    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_43

    :cond_56
    move v3, v2

    :goto_57
    if-eqz v3, :cond_33

    return v1

    :cond_5a
    const/4 p0, -0x1

    return p0
.end method

.method public static final P(Ljava/lang/CharSequence;CIZ)I
    .registers 6

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_18

    instance-of v0, p0, Ljava/lang/String;

    if-nez v0, :cond_f

    goto/32 :goto_18

    :cond_f
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->lastIndexOf(II)I

    move-result p0

    goto/32 :goto_22

    :cond_18
    :goto_18
    const/4 v0, 0x1

    new-array v0, v0, [C

    const/4 v1, 0x0

    aput-char p1, v0, v1

    invoke-static {p0, v0, p2, p3}, Lj3/v;->T(Ljava/lang/CharSequence;[CIZ)I

    move-result p0

    :goto_22
    return p0
.end method

.method public static final Q(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I
    .registers 10

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "string"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p3, :cond_1e

    instance-of v0, p0, Ljava/lang/String;

    if-nez v0, :cond_15

    goto/32 :goto_1e

    :cond_15
    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;I)I

    move-result p0

    goto/32 :goto_28

    :cond_1e
    :goto_1e
    const/4 v3, 0x0

    const/4 v5, 0x1

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v4, p3

    invoke-static/range {v0 .. v5}, Lj3/v;->K(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I

    move-result p0

    :goto_28
    return p0
.end method

.method public static synthetic R(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
    .registers 6

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_8

    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result p2

    :cond_8
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_d

    const/4 p3, 0x0

    :cond_d
    invoke-static {p0, p1, p2, p3}, Lj3/v;->P(Ljava/lang/CharSequence;CIZ)I

    move-result p0

    return p0
.end method

.method public static synthetic S(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I
    .registers 6

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_8

    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result p2

    :cond_8
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_d

    const/4 p3, 0x0

    :cond_d
    invoke-static {p0, p1, p2, p3}, Lj3/v;->Q(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I

    move-result p0

    return p0
.end method

.method public static final T(Ljava/lang/CharSequence;[CIZ)I
    .registers 10

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "chars"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    if-nez p3, :cond_21

    array-length v1, p1

    if-ne v1, v0, :cond_21

    instance-of v1, p0, Ljava/lang/String;

    if-eqz v1, :cond_21

    invoke-static {p1}, Lv2/f;->t([C)C

    move-result p1

    check-cast p0, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->lastIndexOf(II)I

    move-result p0

    return p0

    :cond_21
    invoke-static {p0}, Lj3/v;->H(Ljava/lang/CharSequence;)I

    move-result v1

    invoke-static {p2, v1}, Lg3/j;->c(II)I

    move-result p2

    :goto_29
    const/4 v1, -0x1

    if-ge v1, p2, :cond_4e

    invoke-interface {p0, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    array-length v2, p1

    const/4 v3, 0x0

    move v4, v3

    :goto_33
    if-ge v4, v2, :cond_46

    aget-char v5, p1, v4

    invoke-static {v5, v1, p3}, Lj3/c;->d(CCZ)Z

    move-result v5

    if-eqz v5, :cond_41

    move v3, v0

    goto/32 :goto_46

    :cond_41
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_33

    :cond_46
    :goto_46
    if-eqz v3, :cond_49

    return p2

    :cond_49
    add-int/lit8 p2, p2, -0x1

    goto/32 :goto_29

    :cond_4e
    return v1
.end method

.method public static final U(Ljava/lang/CharSequence;)Li3/c;
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Li3/c<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "\r\n"

    const-string/jumbo v1, "\n"

    const-string/jumbo v2, "\r"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    const/4 v8, 0x0

    move-object v3, p0

    invoke-static/range {v3 .. v8}, Lj3/v;->k0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Li3/c;

    move-result-object p0

    return-object p0
.end method

.method public static final V(Ljava/lang/CharSequence;)Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lj3/v;->U(Ljava/lang/CharSequence;)Li3/c;

    move-result-object p0

    invoke-static {p0}, Li3/d;->g(Li3/c;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final W(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;
    .registers 7

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-ltz p1, :cond_3f

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-gt p1, v0, :cond_18

    const/4 p1, 0x0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p2

    invoke-interface {p0, p1, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0

    :cond_18
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    new-instance v1, Lg3/f;

    const/4 v2, 0x1

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v3

    sub-int/2addr p1, v3

    invoke-direct {v1, v2, p1}, Lg3/f;-><init>(II)V

    invoke-virtual {v1}, Lg3/d;->d()Lv2/b0;

    move-result-object p1

    :goto_2c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3b

    invoke-virtual {p1}, Lv2/b0;->a()I

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto/32 :goto_2c

    :cond_3b
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    return-object v0

    :cond_3f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "Desired length "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " is less than zero."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static X(Ljava/lang/String;IC)Ljava/lang/String;
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lj3/v;->W(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final Y(Ljava/lang/CharSequence;[CIZI)Li3/c;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "[CIZI)",
            "Li3/c<",
            "Lg3/f;",
            ">;"
        }
    .end annotation

    invoke-static {p4}, Lj3/v;->f0(I)V

    new-instance v0, Lj3/e;

    new-instance v1, Lj3/v$a;

    invoke-direct {v1, p1, p3}, Lj3/v$a;-><init>([CZ)V

    invoke-direct {v0, p0, p2, p4, v1}, Lj3/e;-><init>(Ljava/lang/CharSequence;IILd3/c;)V

    return-object v0
.end method

.method private static final Z(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Li3/c;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "[",
            "Ljava/lang/String;",
            "IZI)",
            "Li3/c<",
            "Lg3/f;",
            ">;"
        }
    .end annotation

    invoke-static {p4}, Lj3/v;->f0(I)V

    invoke-static {p1}, Lv2/f;->c([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    new-instance v0, Lj3/e;

    new-instance v1, Lj3/v$b;

    invoke-direct {v1, p1, p3}, Lj3/v$b;-><init>(Ljava/util/List;Z)V

    invoke-direct {v0, p0, p2, p4, v1}, Lj3/e;-><init>(Ljava/lang/CharSequence;IILd3/c;)V

    return-object v0
.end method

.method static synthetic a0(Ljava/lang/CharSequence;[CIZIILjava/lang/Object;)Li3/c;
    .registers 8

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_b

    move p3, v0

    :cond_b
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_10

    move p4, v0

    :cond_10
    invoke-static {p0, p1, p2, p3, p4}, Lj3/v;->Y(Ljava/lang/CharSequence;[CIZI)Li3/c;

    move-result-object p0

    return-object p0
.end method

.method static synthetic b0(Ljava/lang/CharSequence;[Ljava/lang/String;IZIILjava/lang/Object;)Li3/c;
    .registers 8

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_b

    move p3, v0

    :cond_b
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_10

    move p4, v0

    :cond_10
    invoke-static {p0, p1, p2, p3, p4}, Lj3/v;->Z(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Li3/c;

    move-result-object p0

    return-object p0
.end method

.method public static final c0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z
    .registers 10

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "other"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-ltz p3, :cond_3f

    if-ltz p1, :cond_3f

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    sub-int/2addr v1, p4

    if-gt p1, v1, :cond_3f

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v1

    sub-int/2addr v1, p4

    if-le p3, v1, :cond_22

    goto/32 :goto_3f

    :cond_22
    move v1, v0

    :goto_23
    if-ge v1, p4, :cond_3d

    add-int v2, p1, v1

    invoke-interface {p0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    add-int v3, p3, v1

    invoke-interface {p2, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v2, v3, p5}, Lj3/c;->d(CCZ)Z

    move-result v2

    if-nez v2, :cond_38

    return v0

    :cond_38
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_23

    :cond_3d
    const/4 p0, 0x1

    return p0

    :cond_3f
    :goto_3f
    return v0
.end method

.method public static d0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "prefix"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {p0, p1, v0, v1, v2}, Lj3/v;->m0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string p1, "substring(...)"

    invoke-static {p0, p1}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_22
    return-object p0
.end method

.method public static e0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "suffix"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-static {p0, p1, v0, v1, v2}, Lj3/v;->E(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_27

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    sub-int/2addr v1, p1

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string p1, "substring(...)"

    invoke-static {p0, p1}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_27
    return-object p0
.end method

.method public static final f0(I)V
    .registers 3

    if-ltz p0, :cond_6

    const/4 v0, 0x1

    goto/32 :goto_7

    :cond_6
    const/4 v0, 0x0

    :goto_7
    if-eqz v0, :cond_a

    return-void

    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "Limit must be non-negative, but was "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final g0(Ljava/lang/CharSequence;[CZI)Ljava/util/List;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "[CZI)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "delimiters"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1c

    const/4 v0, 0x0

    aget-char p1, p1, v0

    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, p2, p3}, Lj3/v;->h0(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1c
    const/4 v2, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v3, p2

    move v4, p3

    invoke-static/range {v0 .. v6}, Lj3/v;->a0(Ljava/lang/CharSequence;[CIZIILjava/lang/Object;)Li3/c;

    move-result-object p1

    invoke-static {p1}, Li3/d;->a(Li3/c;)Ljava/lang/Iterable;

    move-result-object p1

    new-instance p2, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p1, p3}, Lv2/m;->r(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_50

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lg3/f;

    invoke-static {p0, p3}, Lj3/v;->n0(Ljava/lang/CharSequence;Lg3/f;)Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2, p3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto/32 :goto_3a

    :cond_50
    return-object p2
.end method

.method private static final h0(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/lang/String;",
            "ZI)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-static {p3}, Lj3/v;->f0(I)V

    const/4 v0, 0x0

    invoke-static {p0, p1, v0, p2}, Lj3/v;->J(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_55

    const/4 v3, 0x1

    if-ne p3, v3, :cond_11

    goto/32 :goto_55

    :cond_11
    if-lez p3, :cond_17

    move v4, v3

    goto/32 :goto_18

    :cond_17
    move v4, v0

    :goto_18
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    if-eqz v4, :cond_22

    invoke-static {p3, v6}, Lg3/j;->c(II)I

    move-result v6

    :cond_22
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    :cond_25
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    add-int/2addr v0, v1

    if-eqz v4, :cond_3f

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v6, p3, -0x1

    if-eq v1, v6, :cond_45

    :cond_3f
    invoke-static {p0, p1, v0, p2}, Lj3/v;->J(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I

    move-result v1

    if-ne v1, v2, :cond_25

    :cond_45
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p1

    invoke-interface {p0, v0, p1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v5, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v5

    :cond_55
    :goto_55
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lv2/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i0(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
    .registers 7

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_b

    move p3, v0

    :cond_b
    invoke-static {p0, p1, p2, p3}, Lj3/v;->g0(Ljava/lang/CharSequence;[CZI)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final j0(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Li3/c;
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "[",
            "Ljava/lang/String;",
            "ZI)",
            "Li3/c<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "delimiters"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move v4, p2

    move v5, p3

    invoke-static/range {v1 .. v7}, Lj3/v;->b0(Ljava/lang/CharSequence;[Ljava/lang/String;IZIILjava/lang/Object;)Li3/c;

    move-result-object p1

    new-instance p2, Lj3/v$c;

    invoke-direct {p2, p0}, Lj3/v$c;-><init>(Ljava/lang/CharSequence;)V

    invoke-static {p1, p2}, Li3/d;->f(Li3/c;Ld3/b;)Li3/c;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic k0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Li3/c;
    .registers 7

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_6

    move p2, v0

    :cond_6
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_b

    move p3, v0

    :cond_b
    invoke-static {p0, p1, p2, p3}, Lj3/v;->j0(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Li3/c;

    move-result-object p0

    return-object p0
.end method

.method public static final l0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z
    .registers 9

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "prefix"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_22

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_22

    instance-of v0, p1, Ljava/lang/String;

    if-eqz v0, :cond_22

    check-cast p0, Ljava/lang/String;

    check-cast p1, Ljava/lang/String;

    const/4 p2, 0x0

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-static {p0, p1, p2, v0, v1}, Lj3/l;->x(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p0

    return p0

    :cond_22
    const/4 v1, 0x0

    const/4 v3, 0x0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v4

    move-object v0, p0

    move-object v2, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, Lj3/v;->c0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z

    move-result p0

    return p0
.end method

.method public static synthetic m0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    .registers 5

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_5

    const/4 p2, 0x0

    :cond_5
    invoke-static {p0, p1, p2}, Lj3/v;->l0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    return p0
.end method

.method public static final n0(Ljava/lang/CharSequence;Lg3/f;)Ljava/lang/String;
    .registers 3

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "range"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lg3/f;->h()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p1}, Lg3/f;->g()Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-interface {p0, v0, p1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static o0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .registers 6

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    move v3, v2

    :goto_e
    if-gt v2, v0, :cond_36

    if-nez v3, :cond_16

    move v4, v2

    goto/32 :goto_17

    :cond_16
    move v4, v0

    :goto_17
    invoke-interface {p0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    invoke-static {v4}, Lj3/b;->c(C)Z

    move-result v4

    if-nez v3, :cond_2c

    if-nez v4, :cond_27

    move v3, v1

    goto/32 :goto_e

    :cond_27
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_e

    :cond_2c
    if-nez v4, :cond_31

    goto/32 :goto_36

    :cond_31
    add-int/lit8 v0, v0, -0x1

    goto/32 :goto_e

    :cond_36
    :goto_36
    add-int/2addr v0, v1

    invoke-interface {p0, v2, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic y(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lu2/g;
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lj3/v;->F(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lu2/g;

    move-result-object p0

    return-object p0
.end method

.method public static final z(Ljava/lang/CharSequence;CZ)Z
    .registers 10

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v1, p0

    move v2, p1

    move v4, p2

    invoke-static/range {v1 .. v6}, Lj3/l;->M(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    move-result p0

    if-ltz p0, :cond_16

    const/4 p0, 0x1

    goto/32 :goto_17

    :cond_16
    const/4 p0, 0x0

    :goto_17
    return p0
.end method
