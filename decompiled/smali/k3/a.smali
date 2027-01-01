.class public final Lk3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk3/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lk3/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Lk3/a$a;

.field private static final d:J

.field private static final e:J

.field private static final f:J


# instance fields
.field private final b:J


# direct methods
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lk3/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lk3/a$a;-><init>(Le3/d;)V

    sput-object v0, Lk3/a;->c:Lk3/a$a;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Lk3/a;->d(J)J

    move-result-wide v0

    sput-wide v0, Lk3/a;->d:J

    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-static {v0, v1}, Lk3/c;->b(J)J

    move-result-wide v0

    sput-wide v0, Lk3/a;->e:J

    const-wide v0, -0x3fffffffffffffffL    # -2.0000000000000004

    invoke-static {v0, v1}, Lk3/c;->b(J)J

    move-result-wide v0

    sput-wide v0, Lk3/a;->f:J

    return-void
.end method

.method private static final a(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V
    .registers 11

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_4f

    const/16 p0, 0x2e

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    const/16 p1, 0x30

    invoke-static {p0, p5, p1}, Lj3/l;->X(Ljava/lang/String;IC)Ljava/lang/String;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p3

    const/4 p4, -0x1

    add-int/2addr p3, p4

    const/4 p5, 0x1

    const/4 v0, 0x0

    if-ltz p3, :cond_3a

    :goto_1e
    add-int/lit8 v1, p3, -0x1

    invoke-interface {p0, p3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    if-eq v2, p1, :cond_2a

    move v2, p5

    goto/32 :goto_2b

    :cond_2a
    move v2, v0

    :goto_2b
    if-eqz v2, :cond_31

    move p4, p3

    goto/32 :goto_3a

    :cond_31
    if-gez v1, :cond_36

    goto/32 :goto_3a

    :cond_36
    move p3, v1

    goto/32 :goto_1e

    :cond_3a
    :goto_3a
    add-int/2addr p4, p5

    const-string p1, "append(...)"

    const/4 p3, 0x3

    if-nez p7, :cond_45

    if-ge p4, p3, :cond_45

    goto/32 :goto_49

    :cond_45
    add-int/lit8 p4, p4, 0x2

    div-int/2addr p4, p3

    mul-int/2addr p4, p3

    :goto_49
    invoke-virtual {p2, p0, v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-static {p2, p1}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_4f
    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public static c(JJ)I
    .registers 8

    xor-long v0, p0, p2

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-ltz v2, :cond_1f

    long-to-int v0, v0

    and-int/lit8 v0, v0, 0x1

    if-nez v0, :cond_10

    goto/32 :goto_1f

    :cond_10
    long-to-int v0, p0

    and-int/lit8 v0, v0, 0x1

    long-to-int p2, p2

    and-int/lit8 p2, p2, 0x1

    sub-int/2addr v0, p2

    invoke-static {p0, p1}, Lk3/a;->u(J)Z

    move-result p0

    if-eqz p0, :cond_1e

    neg-int v0, v0

    :cond_1e
    return v0

    :cond_1f
    :goto_1f
    invoke-static {p0, p1, p2, p3}, Le3/f;->g(JJ)I

    move-result p0

    return p0
.end method

.method public static d(J)J
    .registers 7

    invoke-static {}, Lk3/b;->a()Z

    move-result v0

    if-eqz v0, :cond_ae

    invoke-static {p0, p1}, Lk3/a;->s(J)Z

    move-result v0

    if-eqz v0, :cond_43

    new-instance v0, Lg3/i;

    const-wide v1, -0x3ffffffffffa14bfL    # -2.0000000001722644

    const-wide v3, 0x3ffffffffffa14bfL    # 1.9999999999138678

    invoke-direct {v0, v1, v2, v3, v4}, Lg3/i;-><init>(JJ)V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lg3/i;->d(J)Z

    move-result v0

    if-eqz v0, :cond_28

    goto/32 :goto_ae

    :cond_28
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide p0

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " ns is out of nanoseconds range"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_43
    new-instance v0, Lg3/i;

    const-wide v1, -0x3fffffffffffffffL    # -2.0000000000000004

    const-wide v3, 0x3fffffffffffffffL    # 1.9999999999999998

    invoke-direct {v0, v1, v2, v3, v4}, Lg3/i;-><init>(JJ)V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lg3/i;->d(J)Z

    move-result v0

    if-eqz v0, :cond_93

    new-instance v0, Lg3/i;

    const-wide v1, -0x431bde82d7aL

    const-wide v3, 0x431bde82d7aL

    invoke-direct {v0, v1, v2, v3, v4}, Lg3/i;-><init>(JJ)V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lg3/i;->d(J)Z

    move-result v0

    if-nez v0, :cond_78

    goto/32 :goto_ae

    :cond_78
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide p0

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " ms is denormalized"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_93
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide p0

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " ms is out of milliseconds range"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_ae
    :goto_ae
    return-wide p0
.end method

.method public static e(JLjava/lang/Object;)Z
    .registers 7

    instance-of v0, p2, Lk3/a;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    :cond_6
    check-cast p2, Lk3/a;

    invoke-virtual {p2}, Lk3/a;->y()J

    move-result-wide v2

    cmp-long p0, p0, v2

    if-eqz p0, :cond_11

    return v1

    :cond_11
    const/4 p0, 0x1

    return p0
.end method

.method public static final f(J)J
    .registers 3

    invoke-static {p0, p1}, Lk3/a;->u(J)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-static {p0, p1}, Lk3/a;->x(J)J

    move-result-wide p0

    :cond_a
    return-wide p0
.end method

.method public static final g(J)I
    .registers 4

    invoke-static {p0, p1}, Lk3/a;->t(J)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x0

    goto/32 :goto_13

    :cond_a
    invoke-static {p0, p1}, Lk3/a;->i(J)J

    move-result-wide p0

    const/16 v0, 0x18

    int-to-long v0, v0

    rem-long/2addr p0, v0

    long-to-int p0, p0

    :goto_13
    return p0
.end method

.method public static final h(J)J
    .registers 3

    sget-object v0, Lk3/d;->i:Lk3/d;

    invoke-static {p0, p1, v0}, Lk3/a;->v(JLk3/d;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final i(J)J
    .registers 3

    sget-object v0, Lk3/d;->h:Lk3/d;

    invoke-static {p0, p1, v0}, Lk3/a;->v(JLk3/d;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final j(J)J
    .registers 3

    sget-object v0, Lk3/d;->g:Lk3/d;

    invoke-static {p0, p1, v0}, Lk3/a;->v(JLk3/d;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final k(J)J
    .registers 3

    sget-object v0, Lk3/d;->f:Lk3/d;

    invoke-static {p0, p1, v0}, Lk3/a;->v(JLk3/d;)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final l(J)I
    .registers 4

    invoke-static {p0, p1}, Lk3/a;->t(J)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x0

    goto/32 :goto_13

    :cond_a
    invoke-static {p0, p1}, Lk3/a;->j(J)J

    move-result-wide p0

    const/16 v0, 0x3c

    int-to-long v0, v0

    rem-long/2addr p0, v0

    long-to-int p0, p0

    :goto_13
    return p0
.end method

.method public static final m(J)I
    .registers 4

    invoke-static {p0, p1}, Lk3/a;->t(J)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x0

    goto/32 :goto_25

    :cond_a
    invoke-static {p0, p1}, Lk3/a;->r(J)Z

    move-result v0

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide p0

    if-eqz v0, :cond_1f

    const/16 v0, 0x3e8

    int-to-long v0, v0

    rem-long/2addr p0, v0

    invoke-static {p0, p1}, Lk3/c;->c(J)J

    move-result-wide p0

    goto/32 :goto_24

    :cond_1f
    const v0, 0x3b9aca00

    int-to-long v0, v0

    rem-long/2addr p0, v0

    :goto_24
    long-to-int p0, p0

    :goto_25
    return p0
.end method

.method public static final n(J)I
    .registers 4

    invoke-static {p0, p1}, Lk3/a;->t(J)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x0

    goto/32 :goto_13

    :cond_a
    invoke-static {p0, p1}, Lk3/a;->k(J)J

    move-result-wide p0

    const/16 v0, 0x3c

    int-to-long v0, v0

    rem-long/2addr p0, v0

    long-to-int p0, p0

    :goto_13
    return p0
.end method

.method private static final o(J)Lk3/d;
    .registers 2

    invoke-static {p0, p1}, Lk3/a;->s(J)Z

    move-result p0

    if-eqz p0, :cond_b

    sget-object p0, Lk3/d;->c:Lk3/d;

    goto/32 :goto_d

    :cond_b
    sget-object p0, Lk3/d;->e:Lk3/d;

    :goto_d
    return-object p0
.end method

.method private static final p(J)J
    .registers 3

    const/4 v0, 0x1

    shr-long/2addr p0, v0

    return-wide p0
.end method

.method public static q(J)I
    .registers 2

    invoke-static {p0, p1}, Ljava/lang/Long;->hashCode(J)I

    move-result p0

    return p0
.end method

.method private static final r(J)Z
    .registers 2

    long-to-int p0, p0

    const/4 p1, 0x1

    and-int/2addr p0, p1

    if-ne p0, p1, :cond_8

    goto/32 :goto_9

    :cond_8
    const/4 p1, 0x0

    :goto_9
    return p1
.end method

.method private static final s(J)Z
    .registers 2

    long-to-int p0, p0

    const/4 p1, 0x1

    and-int/2addr p0, p1

    if-nez p0, :cond_8

    goto/32 :goto_9

    :cond_8
    const/4 p1, 0x0

    :goto_9
    return p1
.end method

.method public static final t(J)Z
    .registers 4

    sget-wide v0, Lk3/a;->e:J

    cmp-long v0, p0, v0

    if-eqz v0, :cond_13

    sget-wide v0, Lk3/a;->f:J

    cmp-long p0, p0, v0

    if-nez p0, :cond_f

    goto/32 :goto_13

    :cond_f
    const/4 p0, 0x0

    goto/32 :goto_14

    :cond_13
    :goto_13
    const/4 p0, 0x1

    :goto_14
    return p0
.end method

.method public static final u(J)Z
    .registers 4

    const-wide/16 v0, 0x0

    cmp-long p0, p0, v0

    if-gez p0, :cond_a

    const/4 p0, 0x1

    goto/32 :goto_b

    :cond_a
    const/4 p0, 0x0

    :goto_b
    return p0
.end method

.method public static final v(JLk3/d;)J
    .registers 5

    const-string/jumbo v0, "unit"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-wide v0, Lk3/a;->e:J

    cmp-long v0, p0, v0

    if-nez v0, :cond_14

    const-wide p0, 0x7fffffffffffffffL

    goto/32 :goto_2b

    :cond_14
    sget-wide v0, Lk3/a;->f:J

    cmp-long v0, p0, v0

    if-nez v0, :cond_1f

    const-wide/high16 p0, -0x8000000000000000L

    goto/32 :goto_2b

    :cond_1f
    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide v0

    invoke-static {p0, p1}, Lk3/a;->o(J)Lk3/d;

    move-result-object p0

    invoke-static {v0, v1, p0, p2}, Lk3/e;->a(JLk3/d;Lk3/d;)J

    move-result-wide p0

    :goto_2b
    return-wide p0
.end method

.method public static w(J)Ljava/lang/String;
    .registers 16

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-nez v2, :cond_b

    const-string p0, "0s"

    goto/32 :goto_115

    :cond_b
    sget-wide v2, Lk3/a;->e:J

    cmp-long v2, p0, v2

    if-nez v2, :cond_16

    const-string p0, "Infinity"

    goto/32 :goto_115

    :cond_16
    sget-wide v2, Lk3/a;->f:J

    cmp-long v2, p0, v2

    if-nez v2, :cond_21

    const-string p0, "-Infinity"

    goto/32 :goto_115

    :cond_21
    invoke-static {p0, p1}, Lk3/a;->u(J)Z

    move-result v2

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz v2, :cond_31

    const/16 v3, 0x2d

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_31
    invoke-static {p0, p1}, Lk3/a;->f(J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lk3/a;->h(J)J

    move-result-wide v5

    invoke-static {v3, v4}, Lk3/a;->g(J)I

    move-result v7

    invoke-static {v3, v4}, Lk3/a;->l(J)I

    move-result v8

    invoke-static {v3, v4}, Lk3/a;->n(J)I

    move-result v9

    invoke-static {v3, v4}, Lk3/a;->m(J)I

    move-result v10

    cmp-long v0, v5, v0

    const/4 v1, 0x0

    const/4 v12, 0x1

    if-eqz v0, :cond_53

    move v0, v12

    goto/32 :goto_54

    :cond_53
    move v0, v1

    :goto_54
    if-eqz v7, :cond_5a

    move v3, v12

    goto/32 :goto_5b

    :cond_5a
    move v3, v1

    :goto_5b
    if-eqz v8, :cond_61

    move v4, v12

    goto/32 :goto_62

    :cond_61
    move v4, v1

    :goto_62
    if-nez v9, :cond_6d

    if-eqz v10, :cond_69

    goto/32 :goto_6d

    :cond_69
    move v13, v1

    goto/32 :goto_6e

    :cond_6d
    :goto_6d
    move v13, v12

    :goto_6e
    if-eqz v0, :cond_79

    invoke-virtual {v11, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v1, 0x64

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v1, v12

    :cond_79
    const/16 v5, 0x20

    if-nez v3, :cond_83

    if-eqz v0, :cond_93

    if-nez v4, :cond_83

    if-eqz v13, :cond_93

    :cond_83
    add-int/lit8 v6, v1, 0x1

    if-lez v1, :cond_8a

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_8a
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x68

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v1, v6

    :cond_93
    if-nez v4, :cond_9b

    if-eqz v13, :cond_ab

    if-nez v3, :cond_9b

    if-eqz v0, :cond_ab

    :cond_9b
    add-int/lit8 v6, v1, 0x1

    if-lez v1, :cond_a2

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_a2
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x6d

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v1, v6

    :cond_ab
    if-eqz v13, :cond_fd

    add-int/lit8 v13, v1, 0x1

    if-lez v1, :cond_b4

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_b4
    if-nez v9, :cond_ed

    if-nez v0, :cond_ed

    if-nez v3, :cond_ed

    if-eqz v4, :cond_bf

    goto/32 :goto_ed

    :cond_bf
    const v0, 0xf4240

    if-lt v10, v0, :cond_d2

    div-int v6, v10, v0

    rem-int v7, v10, v0

    const/4 v8, 0x6

    const/4 v10, 0x0

    const-string/jumbo v9, "ms"

    :goto_cd
    move-wide v3, p0

    move-object v5, v11

    goto/32 :goto_f9

    :cond_d2
    const/16 v0, 0x3e8

    if-lt v10, v0, :cond_e2

    div-int/lit16 v6, v10, 0x3e8

    rem-int/lit16 v7, v10, 0x3e8

    const/4 v8, 0x3

    const/4 v10, 0x0

    const-string/jumbo v9, "us"

    goto/32 :goto_cd

    :cond_e2
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "ns"

    invoke-virtual {v11, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/32 :goto_fc

    :cond_ed
    :goto_ed
    const/16 v8, 0x9

    const/4 v0, 0x0

    const-string/jumbo v1, "s"

    move-wide v3, p0

    move-object v5, v11

    move v6, v9

    move v7, v10

    move-object v9, v1

    move v10, v0

    :goto_f9
    invoke-static/range {v3 .. v10}, Lk3/a;->a(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V

    :goto_fc
    move v1, v13

    :cond_fd
    if-eqz v2, :cond_10c

    if-le v1, v12, :cond_10c

    const/16 p0, 0x28

    invoke-virtual {v11, v12, p0}, Ljava/lang/StringBuilder;->insert(IC)Ljava/lang/StringBuilder;

    move-result-object p0

    const/16 p1, 0x29

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_10c
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p0, p1}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_115
    return-object p0
.end method

.method public static final x(J)J
    .registers 4

    invoke-static {p0, p1}, Lk3/a;->p(J)J

    move-result-wide v0

    neg-long v0, v0

    long-to-int p0, p0

    and-int/lit8 p0, p0, 0x1

    invoke-static {v0, v1, p0}, Lk3/c;->a(JI)J

    move-result-wide p0

    return-wide p0
.end method


# virtual methods
.method public b(J)I
    .registers 5

    iget-wide v0, p0, Lk3/a;->b:J

    invoke-static {v0, v1, p1, p2}, Lk3/a;->c(JJ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .registers 4

    check-cast p1, Lk3/a;

    invoke-virtual {p1}, Lk3/a;->y()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lk3/a;->b(J)I

    move-result p1

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 4

    iget-wide v0, p0, Lk3/a;->b:J

    invoke-static {v0, v1, p1}, Lk3/a;->e(JLjava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public hashCode()I
    .registers 3

    iget-wide v0, p0, Lk3/a;->b:J

    invoke-static {v0, v1}, Lk3/a;->q(J)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    iget-wide v0, p0, Lk3/a;->b:J

    invoke-static {v0, v1}, Lk3/a;->w(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic y()J
    .registers 3

    iget-wide v0, p0, Lk3/a;->b:J

    return-wide v0
.end method
