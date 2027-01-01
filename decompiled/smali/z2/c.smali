.class public final Lz2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private static final a(III)I
    .registers 3

    invoke-static {p0, p2}, Lz2/c;->e(II)I

    move-result p0

    invoke-static {p1, p2}, Lz2/c;->e(II)I

    move-result p1

    sub-int/2addr p0, p1

    invoke-static {p0, p2}, Lz2/c;->e(II)I

    move-result p0

    return p0
.end method

.method private static final b(JJJ)J
    .registers 6

    invoke-static {p0, p1, p4, p5}, Lz2/c;->f(JJ)J

    move-result-wide p0

    invoke-static {p2, p3, p4, p5}, Lz2/c;->f(JJ)J

    move-result-wide p2

    sub-long/2addr p0, p2

    invoke-static {p0, p1, p4, p5}, Lz2/c;->f(JJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final c(III)I
    .registers 3

    if-lez p2, :cond_f

    if-lt p0, p1, :cond_7

    goto/32 :goto_1c

    :cond_7
    invoke-static {p1, p0, p2}, Lz2/c;->a(III)I

    move-result p0

    sub-int/2addr p1, p0

    goto/32 :goto_1c

    :cond_f
    if-gez p2, :cond_1d

    if-gt p0, p1, :cond_16

    goto/32 :goto_1c

    :cond_16
    neg-int p2, p2

    invoke-static {p0, p1, p2}, Lz2/c;->a(III)I

    move-result p0

    add-int/2addr p1, p0

    :goto_1c
    return p1

    :cond_1d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Step is zero."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(JJJ)J
    .registers 13

    const-wide/16 v0, 0x0

    cmp-long v0, p4, v0

    if-lez v0, :cond_18

    cmp-long v0, p0, p2

    if-ltz v0, :cond_d

    goto/32 :goto_29

    :cond_d
    move-wide v0, p2

    move-wide v2, p0

    move-wide v4, p4

    invoke-static/range {v0 .. v5}, Lz2/c;->b(JJJ)J

    move-result-wide p0

    sub-long/2addr p2, p0

    goto/32 :goto_29

    :cond_18
    if-gez v0, :cond_2a

    cmp-long v0, p0, p2

    if-gtz v0, :cond_21

    goto/32 :goto_29

    :cond_21
    neg-long v5, p4

    move-wide v1, p0

    move-wide v3, p2

    invoke-static/range {v1 .. v6}, Lz2/c;->b(JJJ)J

    move-result-wide p0

    add-long/2addr p2, p0

    :goto_29
    return-wide p2

    :cond_2a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Step is zero."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static final e(II)I
    .registers 2

    rem-int/2addr p0, p1

    if-ltz p0, :cond_6

    goto/32 :goto_7

    :cond_6
    add-int/2addr p0, p1

    :goto_7
    return p0
.end method

.method private static final f(JJ)J
    .registers 6

    rem-long/2addr p0, p2

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-ltz v0, :cond_a

    goto/32 :goto_b

    :cond_a
    add-long/2addr p0, p2

    :goto_b
    return-wide p0
.end method
