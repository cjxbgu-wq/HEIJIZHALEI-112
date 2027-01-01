.class public final Lm3/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B

.field private static final b:Lb4/w;

.field private static final c:Ll3/u;

.field private static final d:Ll3/b0;

.field private static final e:Ll3/d0;


# direct methods
.method static constructor <clinit>()V
    .registers 10

    const/4 v0, 0x0

    new-array v8, v0, [B

    sput-object v8, Lm3/p;->a:[B

    sget-object v1, Lb4/w;->e:Lb4/w$a;

    const/4 v2, 0x5

    new-array v2, v2, [Lb4/g;

    sget-object v3, Lb4/g;->e:Lb4/g$a;

    const-string/jumbo v4, "efbbbf"

    invoke-virtual {v3, v4}, Lb4/g$a;->a(Ljava/lang/String;)Lb4/g;

    move-result-object v4

    aput-object v4, v2, v0

    const-string/jumbo v4, "feff"

    invoke-virtual {v3, v4}, Lb4/g$a;->a(Ljava/lang/String;)Lb4/g;

    move-result-object v4

    const/4 v9, 0x1

    aput-object v4, v2, v9

    const-string/jumbo v4, "fffe"

    invoke-virtual {v3, v4}, Lb4/g$a;->a(Ljava/lang/String;)Lb4/g;

    move-result-object v4

    const/4 v5, 0x2

    aput-object v4, v2, v5

    const-string/jumbo v4, "0000ffff"

    invoke-virtual {v3, v4}, Lb4/g$a;->a(Ljava/lang/String;)Lb4/g;

    move-result-object v4

    const/4 v5, 0x3

    aput-object v4, v2, v5

    const-string/jumbo v4, "ffff0000"

    invoke-virtual {v3, v4}, Lb4/g$a;->a(Ljava/lang/String;)Lb4/g;

    move-result-object v3

    const/4 v4, 0x4

    aput-object v3, v2, v4

    invoke-virtual {v1, v2}, Lb4/w$a;->d([Lb4/g;)Lb4/w;

    move-result-object v1

    sput-object v1, Lm3/p;->b:Lb4/w;

    sget-object v1, Ll3/u;->c:Ll3/u$b;

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {v1, v0}, Ll3/u$b;->a([Ljava/lang/String;)Ll3/u;

    move-result-object v0

    sput-object v0, Lm3/p;->c:Ll3/u;

    sget-object v1, Ll3/b0;->a:Ll3/b0$a;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x7

    const/4 v7, 0x0

    move-object v2, v8

    invoke-static/range {v1 .. v7}, Ll3/b0$a;->d(Ll3/b0$a;[BLl3/x;IIILjava/lang/Object;)Ll3/b0;

    move-result-object v0

    sput-object v0, Lm3/p;->d:Ll3/b0;

    sget-object v0, Ll3/d0;->b:Ll3/d0$a;

    const/4 v1, 0x0

    invoke-static {v0, v8, v1, v9, v1}, Ll3/d0$a;->c(Ll3/d0$a;[BLl3/x;ILjava/lang/Object;)Ll3/d0;

    move-result-object v0

    sput-object v0, Lm3/p;->e:Ll3/d0;

    return-void
.end method

.method public static final A(C)I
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

    goto/32 :goto_3c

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

    goto/32 :goto_3c

    :cond_2a
    const/16 v0, 0x41

    if-gt v0, p0, :cond_35

    const/16 v3, 0x47

    if-ge p0, v3, :cond_35

    goto/32 :goto_36

    :cond_35
    move v1, v2

    :goto_36
    if-eqz v1, :cond_3b

    goto/32 :goto_24

    :cond_3b
    const/4 p0, -0x1

    :goto_3c
    return p0
.end method

.method public static final B(Lb4/f;)I
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lb4/f;->H()B

    move-result v0

    const/16 v1, 0xff

    invoke-static {v0, v1}, Lm3/p;->b(BI)I

    move-result v0

    shl-int/lit8 v0, v0, 0x10

    invoke-interface {p0}, Lb4/f;->H()B

    move-result v2

    invoke-static {v2, v1}, Lm3/p;->b(BI)I

    move-result v2

    shl-int/lit8 v2, v2, 0x8

    or-int/2addr v0, v2

    invoke-interface {p0}, Lb4/f;->H()B

    move-result p0

    invoke-static {p0, v1}, Lm3/p;->b(BI)I

    move-result p0

    or-int/2addr p0, v0

    return p0
.end method

.method public static final C(Lb4/d;B)I
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_7
    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result v1

    if-nez v1, :cond_1d

    const-wide/16 v1, 0x0

    invoke-virtual {p0, v1, v2}, Lb4/d;->N(J)B

    move-result v1

    if-ne v1, p1, :cond_1d

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p0}, Lb4/d;->H()B

    goto/32 :goto_7

    :cond_1d
    return v0
.end method

.method public static final D(Ljava/lang/String;J)J
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_6
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p1
    :try_end_a
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_a} :catch_a

    :catch_a
    return-wide p1
.end method

.method public static final E(Ljava/lang/String;I)I
    .registers 4

    if-eqz p0, :cond_1f

    :try_start_2
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_6
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_6} :catch_1f

    const-wide/32 v0, 0x7fffffff

    cmp-long v0, p0, v0

    if-lez v0, :cond_13

    const p0, 0x7fffffff

    goto/32 :goto_1e

    :cond_13
    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-gez v0, :cond_1d

    const/4 p0, 0x0

    goto/32 :goto_1e

    :cond_1d
    long-to-int p0, p0

    :goto_1e
    return p0

    :catch_1f
    :cond_1f
    return p1
.end method

.method public static final F(Ljava/lang/String;II)Ljava/lang/String;
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lm3/p;->r(Ljava/lang/String;II)I

    move-result p1

    invoke-static {p0, p1, p2}, Lm3/p;->t(Ljava/lang/String;II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string p1, "substring(...)"

    invoke-static {p0, p1}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static synthetic G(Ljava/lang/String;IIILjava/lang/Object;)Ljava/lang/String;
    .registers 5

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_5

    const/4 p1, 0x0

    :cond_5
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_d

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p2

    :cond_d
    invoke-static {p0, p1, p2}, Lm3/p;->F(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final H(Ljava/lang/Exception;Ljava/util/List;)Ljava/lang/Throwable;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Exception;",
            ">;)",
            "Ljava/lang/Throwable;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "suppressed"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_10
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Exception;

    invoke-static {p0, v0}, Lu2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto/32 :goto_10

    :cond_22
    return-object p0
.end method

.method public static final I(Lb4/e;I)V
    .registers 3

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    ushr-int/lit8 v0, p1, 0x10

    and-int/lit16 v0, v0, 0xff

    invoke-interface {p0, v0}, Lb4/e;->B(I)Lb4/e;

    ushr-int/lit8 v0, p1, 0x8

    and-int/lit16 v0, v0, 0xff

    invoke-interface {p0, v0}, Lb4/e;->B(I)Lb4/e;

    and-int/lit16 p1, p1, 0xff

    invoke-interface {p0, p1}, Lb4/e;->B(I)Lb4/e;

    return-void
.end method

.method public static final a(Ljava/util/List;Ljava/lang/Object;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TE;>;TE;)V"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_f
    return-void
.end method

.method public static final b(BI)I
    .registers 2

    and-int/2addr p0, p1

    return p0
.end method

.method public static final c(SI)I
    .registers 2

    and-int/2addr p0, p1

    return p0
.end method

.method public static final d(IJ)J
    .registers 5

    int-to-long v0, p0

    and-long p0, v0, p1

    return-wide p0
.end method

.method public static final e(JJJ)V
    .registers 10

    or-long v0, p2, p4

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_13

    cmp-long v0, p2, p0

    if-gtz v0, :cond_13

    sub-long v0, p0, p2

    cmp-long p4, v0, p4

    if-ltz p4, :cond_13

    return-void

    :cond_13
    new-instance p4, Ljava/lang/ArrayIndexOutOfBoundsException;

    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "length="

    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ", offset="

    invoke-virtual {p5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ", count="

    invoke-virtual {p5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p4, p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p4
.end method

.method public static final f(Ljava/io/Closeable;)V
    .registers 2

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_6
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_9} :catch_a
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_9} :catch_9

    :catch_9
    return-void

    :catch_a
    move-exception p0

    throw p0
.end method

.method public static final g([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .registers 3

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    add-int/lit8 v0, v0, 0x1

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    const-string/jumbo v0, "copyOf(...)"

    invoke-static {p0, v0}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, [Ljava/lang/String;

    invoke-static {p0}, Lv2/f;->q([Ljava/lang/Object;)I

    move-result v0

    aput-object p1, p0, v0

    return-object p0
.end method

.method public static final h(Ljava/lang/String;CII)I
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_6
    if-ge p2, p3, :cond_14

    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, p1, :cond_f

    return p2

    :cond_f
    add-int/lit8 p2, p2, 0x1

    goto/32 :goto_6

    :cond_14
    return p3
.end method

.method public static final i(Ljava/lang/String;Ljava/lang/String;II)I
    .registers 8

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "delimiters"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_c
    if-ge p2, p3, :cond_21

    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v0, v1, v2, v3}, Lj3/l;->B(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1c

    return p2

    :cond_1c
    add-int/lit8 p2, p2, 0x1

    goto/32 :goto_c

    :cond_21
    return p3
.end method

.method public static synthetic j(Ljava/lang/String;CIIILjava/lang/Object;)I
    .registers 6

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_5

    const/4 p2, 0x0

    :cond_5
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_d

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p3

    :cond_d
    invoke-static {p0, p1, p2, p3}, Lm3/p;->h(Ljava/lang/String;CII)I

    move-result p0

    return p0
.end method

.method public static final k()Ll3/u;
    .registers 1

    sget-object v0, Lm3/p;->c:Ll3/u;

    return-object v0
.end method

.method public static final l()Ll3/b0;
    .registers 1

    sget-object v0, Lm3/p;->d:Ll3/b0;

    return-object v0
.end method

.method public static final m()Ll3/d0;
    .registers 1

    sget-object v0, Lm3/p;->e:Ll3/d0;

    return-object v0
.end method

.method public static final n()Lb4/w;
    .registers 1

    sget-object v0, Lm3/p;->b:Lb4/w;

    return-object v0
.end method

.method public static final o([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Ljava/util/Comparator<",
            "-",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "comparator"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_15

    move v0, v1

    goto/32 :goto_16

    :cond_15
    move v0, v2

    :goto_16
    if-nez v0, :cond_49

    if-eqz p1, :cond_49

    array-length v0, p1

    if-nez v0, :cond_21

    move v0, v1

    goto/32 :goto_22

    :cond_21
    move v0, v2

    :goto_22
    if-eqz v0, :cond_27

    goto/32 :goto_49

    :cond_27
    array-length v0, p0

    move v3, v2

    :goto_29
    if-ge v3, v0, :cond_49

    aget-object v4, p0, v3

    invoke-static {p1}, Le3/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object v5

    :cond_31
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_44

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {p2, v4, v6}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v6

    if-nez v6, :cond_31

    return v1

    :cond_44
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_29

    :cond_49
    :goto_49
    return v2
.end method

.method public static final p([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Comparator<",
            "Ljava/lang/String;",
            ">;)I"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "value"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "comparator"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    :goto_15
    if-ge v2, v0, :cond_2e

    aget-object v3, p0, v2

    invoke-interface {p2, v3, p1}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v3

    if-nez v3, :cond_23

    const/4 v3, 0x1

    goto/32 :goto_24

    :cond_23
    move v3, v1

    :goto_24
    if-eqz v3, :cond_29

    goto/32 :goto_2f

    :cond_29
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_15

    :cond_2e
    const/4 v2, -0x1

    :goto_2f
    return v2
.end method

.method public static final q(Ljava/lang/String;)I
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_b
    if-ge v1, v0, :cond_2a

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x1f

    invoke-static {v2, v3}, Le3/f;->f(II)I

    move-result v3

    if-lez v3, :cond_29

    const/16 v3, 0x7f

    invoke-static {v2, v3}, Le3/f;->f(II)I

    move-result v2

    if-ltz v2, :cond_24

    goto/32 :goto_29

    :cond_24
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_b

    :cond_29
    :goto_29
    return v1

    :cond_2a
    const/4 p0, -0x1

    return p0
.end method

.method public static final r(Ljava/lang/String;II)I
    .registers 7

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_6
    if-ge p1, p2, :cond_4f

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x9

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_16

    :goto_12
    move v1, v3

    goto/32 :goto_1e

    :cond_16
    const/16 v1, 0xa

    if-ne v0, v1, :cond_1d

    goto/32 :goto_12

    :cond_1d
    move v1, v2

    :goto_1e
    if-eqz v1, :cond_24

    :goto_20
    move v1, v3

    goto/32 :goto_2c

    :cond_24
    const/16 v1, 0xc

    if-ne v0, v1, :cond_2b

    goto/32 :goto_20

    :cond_2b
    move v1, v2

    :goto_2c
    if-eqz v1, :cond_32

    :goto_2e
    move v1, v3

    goto/32 :goto_3a

    :cond_32
    const/16 v1, 0xd

    if-ne v0, v1, :cond_39

    goto/32 :goto_2e

    :cond_39
    move v1, v2

    :goto_3a
    if-eqz v1, :cond_40

    :goto_3c
    move v2, v3

    goto/32 :goto_47

    :cond_40
    const/16 v1, 0x20

    if-ne v0, v1, :cond_47

    goto/32 :goto_3c

    :cond_47
    :goto_47
    if-nez v2, :cond_4a

    return p1

    :cond_4a
    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_6

    :cond_4f
    return p2
.end method

.method public static synthetic s(Ljava/lang/String;IIILjava/lang/Object;)I
    .registers 5

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_5

    const/4 p1, 0x0

    :cond_5
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_d

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p2

    :cond_d
    invoke-static {p0, p1, p2}, Lm3/p;->r(Ljava/lang/String;II)I

    move-result p0

    return p0
.end method

.method public static final t(Ljava/lang/String;II)I
    .registers 7

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    sub-int/2addr p2, v0

    if-gt p1, p2, :cond_53

    :goto_a
    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x9

    const/4 v3, 0x0

    if-ne v1, v2, :cond_17

    :goto_13
    move v2, v0

    goto/32 :goto_1f

    :cond_17
    const/16 v2, 0xa

    if-ne v1, v2, :cond_1e

    goto/32 :goto_13

    :cond_1e
    move v2, v3

    :goto_1f
    if-eqz v2, :cond_25

    :goto_21
    move v2, v0

    goto/32 :goto_2d

    :cond_25
    const/16 v2, 0xc

    if-ne v1, v2, :cond_2c

    goto/32 :goto_21

    :cond_2c
    move v2, v3

    :goto_2d
    if-eqz v2, :cond_33

    :goto_2f
    move v2, v0

    goto/32 :goto_3b

    :cond_33
    const/16 v2, 0xd

    if-ne v1, v2, :cond_3a

    goto/32 :goto_2f

    :cond_3a
    move v2, v3

    :goto_3b
    if-eqz v2, :cond_41

    :goto_3d
    move v3, v0

    goto/32 :goto_48

    :cond_41
    const/16 v2, 0x20

    if-ne v1, v2, :cond_48

    goto/32 :goto_3d

    :cond_48
    :goto_48
    if-nez v3, :cond_4c

    add-int/2addr p2, v0

    return p2

    :cond_4c
    if-eq p2, p1, :cond_53

    add-int/lit8 p2, p2, -0x1

    goto/32 :goto_a

    :cond_53
    return p1
.end method

.method public static synthetic u(Ljava/lang/String;IIILjava/lang/Object;)I
    .registers 5

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_5

    const/4 p1, 0x0

    :cond_5
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_d

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p2

    :cond_d
    invoke-static {p0, p1, p2}, Lm3/p;->t(Ljava/lang/String;II)I

    move-result p0

    return p0
.end method

.method public static final v(Ljava/lang/String;I)I
    .registers 5

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    :goto_a
    if-ge p1, v0, :cond_1e

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x20

    if-eq v1, v2, :cond_19

    const/16 v2, 0x9

    if-eq v1, v2, :cond_19

    return p1

    :cond_19
    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_a

    :cond_1e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    return p0
.end method

.method public static final w(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    const-string/jumbo v0, "a"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "b"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-static {}, Lv2/m;->c()Ljava/util/List;

    move-result-object v0

    :cond_18
    :goto_18
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_2c

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_27

    goto/32 :goto_2c

    :cond_27
    invoke-static {v0}, Lv2/m;->a(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_2c
    :goto_2c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_39

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_39
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/32 :goto_18
.end method

.method public static final x([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "Ljava/util/Comparator<",
            "-",
            "Ljava/lang/String;",
            ">;)[",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "other"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "comparator"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_1a
    if-ge v3, v1, :cond_3a

    aget-object v4, p0, v3

    array-length v5, p1

    move v6, v2

    :goto_20
    if-ge v6, v5, :cond_35

    aget-object v7, p1, v6

    invoke-interface {p2, v4, v7}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v7

    if-nez v7, :cond_30

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/32 :goto_35

    :cond_30
    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_20

    :cond_35
    :goto_35
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_1a

    :cond_3a
    new-array p0, v2, [Ljava/lang/String;

    invoke-interface {v0, p0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    return-object p0
.end method

.method public static final y(Ljava/lang/String;)Z
    .registers 3

    const-string/jumbo v0, "name"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "Authorization"

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2f

    const-string/jumbo v0, "Cookie"

    invoke-static {p0, v0, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2f

    const-string/jumbo v0, "Proxy-Authorization"

    invoke-static {p0, v0, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2f

    const-string/jumbo v0, "Set-Cookie"

    invoke-static {p0, v0, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_2e

    goto/32 :goto_2f

    :cond_2e
    const/4 v1, 0x0

    :cond_2f
    :goto_2f
    return v1
.end method

.method public static final z(Lj3/j;Ljava/lang/CharSequence;I)Lj3/h;
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "input"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, Lj3/j;->a(Ljava/lang/CharSequence;I)Lj3/h;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_14

    return-object p1

    :cond_14
    invoke-interface {p0}, Lj3/h;->c()Lg3/f;

    move-result-object v0

    invoke-virtual {v0}, Lg3/d;->a()I

    move-result v0

    if-eq v0, p2, :cond_1f

    return-object p1

    :cond_1f
    return-object p0
.end method
