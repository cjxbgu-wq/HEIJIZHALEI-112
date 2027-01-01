.class public final Lr3/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lb4/g;

.field private static final b:Lb4/g;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    sget-object v0, Lb4/g;->e:Lb4/g$a;

    const-string/jumbo v1, "\"\\"

    invoke-virtual {v0, v1}, Lb4/g$a;->c(Ljava/lang/String;)Lb4/g;

    move-result-object v1

    sput-object v1, Lr3/e;->a:Lb4/g;

    const-string/jumbo v1, "\t ,="

    invoke-virtual {v0, v1}, Lb4/g$a;->c(Ljava/lang/String;)Lb4/g;

    move-result-object v0

    sput-object v0, Lr3/e;->b:Lb4/g;

    return-void
.end method

.method public static final a(Ll3/u;Ljava/lang/String;)Ljava/util/List;
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll3/u;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ll3/h;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "headerName"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Ll3/u;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_16
    if-ge v2, v1, :cond_49

    invoke-virtual {p0, v2}, Ll3/u;->c(I)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {p1, v3, v4}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_44

    new-instance v3, Lb4/d;

    invoke-direct {v3}, Lb4/d;-><init>()V

    invoke-virtual {p0, v2}, Ll3/u;->e(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lb4/d;->q0(Ljava/lang/String;)Lb4/d;

    move-result-object v3

    :try_start_30
    invoke-static {v3, v0}, Lr3/e;->c(Lb4/d;Ljava/util/List;)V
    :try_end_33
    .catch Ljava/io/EOFException; {:try_start_30 .. :try_end_33} :catch_36

    goto/32 :goto_44

    :catch_36
    move-exception v3

    sget-object v4, Lw3/h;->a:Lw3/h$a;

    invoke-virtual {v4}, Lw3/h$a;->g()Lw3/h;

    move-result-object v4

    const/4 v5, 0x5

    const-string/jumbo v6, "Unable to parse challenge"

    invoke-virtual {v4, v6, v5, v3}, Lw3/h;->j(Ljava/lang/String;ILjava/lang/Throwable;)V

    :cond_44
    :goto_44
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_16

    :cond_49
    return-object v0
.end method

.method public static final b(Ll3/c0;)Z
    .registers 9

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ll3/c0;->Z()Ll3/a0;

    move-result-object v0

    invoke-virtual {v0}, Ll3/a0;->g()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "HEAD"

    invoke-static {v0, v1}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_19

    return v1

    :cond_19
    invoke-virtual {p0}, Ll3/c0;->M()I

    move-result v0

    const/16 v2, 0x64

    const/4 v3, 0x1

    if-lt v0, v2, :cond_26

    const/16 v2, 0xc8

    if-lt v0, v2, :cond_2f

    :cond_26
    const/16 v2, 0xcc

    if-eq v0, v2, :cond_2f

    const/16 v2, 0x130

    if-eq v0, v2, :cond_2f

    return v3

    :cond_2f
    invoke-static {p0}, Lm3/s;->i(Ll3/c0;)J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long v0, v4, v6

    if-nez v0, :cond_4f

    const/4 v0, 0x2

    const-string/jumbo v2, "Transfer-Encoding"

    const/4 v4, 0x0

    invoke-static {p0, v2, v4, v0, v4}, Ll3/c0;->R(Ll3/c0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string/jumbo v0, "chunked"

    invoke-static {v0, p0, v3}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p0

    if-eqz p0, :cond_4e

    goto/32 :goto_4f

    :cond_4e
    return v1

    :cond_4f
    :goto_4f
    return v3
.end method

.method private static final c(Lb4/d;Ljava/util/List;)V
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb4/d;",
            "Ljava/util/List<",
            "Ll3/h;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    :goto_1
    move-object v1, v0

    :goto_2
    if-nez v1, :cond_e

    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    invoke-static {p0}, Lr3/e;->e(Lb4/d;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_e

    return-void

    :cond_e
    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    move-result v2

    invoke-static {p0}, Lr3/e;->e(Lb4/d;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2c

    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result p0

    if-nez p0, :cond_1f

    return-void

    :cond_1f
    new-instance p0, Ll3/h;

    invoke-static {}, Lv2/d0;->c()Ljava/util/Map;

    move-result-object v0

    invoke-direct {p0, v1, v0}, Ll3/h;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void

    :cond_2c
    const/16 v4, 0x3d

    invoke-static {p0, v4}, Lm3/p;->C(Lb4/d;B)I

    move-result v5

    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    move-result v6

    if-nez v2, :cond_6b

    if-nez v6, :cond_40

    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result v2

    if-eqz v2, :cond_6b

    :cond_40
    new-instance v2, Ll3/h;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v3, "="

    invoke-static {v3, v5}, Lj3/l;->p(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v3

    const-string/jumbo v4, "singletonMap(...)"

    invoke-static {v3, v4}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v2, v1, v3}, Ll3/h;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/32 :goto_1

    :cond_6b
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-static {p0, v4}, Lm3/p;->C(Lb4/d;B)I

    move-result v6

    add-int/2addr v5, v6

    :goto_75
    if-nez v3, :cond_85

    invoke-static {p0}, Lr3/e;->e(Lb4/d;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    move-result v5

    if-nez v5, :cond_c2

    invoke-static {p0, v4}, Lm3/p;->C(Lb4/d;B)I

    move-result v5

    :cond_85
    if-eqz v5, :cond_c2

    const/4 v6, 0x1

    if-le v5, v6, :cond_8b

    return-void

    :cond_8b
    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    move-result v6

    if-eqz v6, :cond_92

    return-void

    :cond_92
    const/16 v6, 0x22

    invoke-static {p0, v6}, Lr3/e;->h(Lb4/d;B)Z

    move-result v6

    if-eqz v6, :cond_a1

    invoke-static {p0}, Lr3/e;->d(Lb4/d;)Ljava/lang/String;

    move-result-object v6

    goto/32 :goto_a5

    :cond_a1
    invoke-static {p0}, Lr3/e;->e(Lb4/d;)Ljava/lang/String;

    move-result-object v6

    :goto_a5
    if-nez v6, :cond_a8

    return-void

    :cond_a8
    invoke-interface {v2, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_b1

    return-void

    :cond_b1
    invoke-static {p0}, Lr3/e;->g(Lb4/d;)Z

    move-result v3

    if-nez v3, :cond_be

    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result v3

    if-nez v3, :cond_be

    return-void

    :cond_be
    move-object v3, v0

    goto/32 :goto_75

    :cond_c2
    new-instance v4, Ll3/h;

    invoke-direct {v4, v1, v2}, Ll3/h;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {p1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v1, v3

    goto/32 :goto_2
.end method

.method private static final d(Lb4/d;)Ljava/lang/String;
    .registers 13

    invoke-virtual {p0}, Lb4/d;->H()B

    move-result v0

    const/16 v1, 0x22

    if-ne v0, v1, :cond_c

    const/4 v0, 0x1

    goto/32 :goto_d

    :cond_c
    const/4 v0, 0x0

    :goto_d
    if-eqz v0, :cond_4c

    new-instance v0, Lb4/d;

    invoke-direct {v0}, Lb4/d;-><init>()V

    :goto_14
    sget-object v2, Lr3/e;->a:Lb4/g;

    invoke-virtual {p0, v2}, Lb4/d;->P(Lb4/g;)J

    move-result-wide v2

    const-wide/16 v4, -0x1

    cmp-long v4, v2, v4

    const/4 v5, 0x0

    if-nez v4, :cond_22

    return-object v5

    :cond_22
    invoke-virtual {p0, v2, v3}, Lb4/d;->N(J)B

    move-result v4

    if-ne v4, v1, :cond_33

    invoke-virtual {v0, p0, v2, v3}, Lb4/d;->F(Lb4/d;J)V

    invoke-virtual {p0}, Lb4/d;->H()B

    invoke-virtual {v0}, Lb4/d;->Z()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_33
    invoke-virtual {p0}, Lb4/d;->c0()J

    move-result-wide v6

    const-wide/16 v8, 0x1

    add-long v10, v2, v8

    cmp-long v4, v6, v10

    if-nez v4, :cond_40

    return-object v5

    :cond_40
    invoke-virtual {v0, p0, v2, v3}, Lb4/d;->F(Lb4/d;J)V

    invoke-virtual {p0}, Lb4/d;->H()B

    invoke-virtual {v0, p0, v8, v9}, Lb4/d;->F(Lb4/d;J)V

    goto/32 :goto_14

    :cond_4c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Failed requirement."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static final e(Lb4/d;)Ljava/lang/String;
    .registers 5

    sget-object v0, Lr3/e;->b:Lb4/g;

    invoke-virtual {p0, v0}, Lb4/d;->P(Lb4/g;)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v2, v0, v2

    if-nez v2, :cond_10

    invoke-virtual {p0}, Lb4/d;->c0()J

    move-result-wide v0

    :cond_10
    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1d

    invoke-virtual {p0, v0, v1}, Lb4/d;->e(J)Ljava/lang/String;

    move-result-object p0

    goto/32 :goto_1e

    :cond_1d
    const/4 p0, 0x0

    :goto_1e
    return-object p0
.end method

.method public static final f(Ll3/o;Ll3/v;Ll3/u;)V
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "url"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "headers"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ll3/o;->b:Ll3/o;

    if-ne p0, v0, :cond_17

    return-void

    :cond_17
    sget-object v0, Ll3/n;->k:Ll3/n$a;

    invoke-virtual {v0, p1, p2}, Ll3/n$a;->e(Ll3/v;Ll3/u;)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_24

    return-void

    :cond_24
    invoke-interface {p0, p1, p2}, Ll3/o;->b(Ll3/v;Ljava/util/List;)V

    return-void
.end method

.method private static final g(Lb4/d;)Z
    .registers 6

    const/4 v0, 0x0

    const/4 v1, 0x1

    move v2, v0

    :goto_3
    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result v3

    if-nez v3, :cond_32

    const-wide/16 v3, 0x0

    invoke-virtual {p0, v3, v4}, Lb4/d;->N(J)B

    move-result v3

    const/16 v4, 0x2c

    if-ne v3, v4, :cond_1a

    invoke-virtual {p0}, Lb4/d;->H()B

    move v2, v1

    goto/32 :goto_3

    :cond_1a
    const/16 v4, 0x20

    if-ne v3, v4, :cond_22

    :goto_1e
    move v3, v1

    goto/32 :goto_2a

    :cond_22
    const/16 v4, 0x9

    if-ne v3, v4, :cond_29

    goto/32 :goto_1e

    :cond_29
    move v3, v0

    :goto_2a
    if-eqz v3, :cond_32

    invoke-virtual {p0}, Lb4/d;->H()B

    goto/32 :goto_3

    :cond_32
    return v2
.end method

.method private static final h(Lb4/d;B)Z
    .registers 4

    invoke-virtual {p0}, Lb4/d;->z()Z

    move-result v0

    if-nez v0, :cond_12

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, Lb4/d;->N(J)B

    move-result p0

    if-ne p0, p1, :cond_12

    const/4 p0, 0x1

    goto/32 :goto_13

    :cond_12
    const/4 p0, 0x0

    :goto_13
    return p0
.end method
