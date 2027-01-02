.class public abstract Lw1/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg1/o;


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private e(Lg1/c;Ljava/util/Map;)Lg1/q;
    .registers 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg1/c;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Lg1/q;"
        }
    .end annotation

    move-object/from16 v0, p2

    invoke-virtual/range {p1 .. p1}, Lg1/c;->d()I

    move-result v1

    invoke-virtual/range {p1 .. p1}, Lg1/c;->c()I

    move-result v2

    new-instance v3, Ln1/a;

    invoke-direct {v3, v1}, Ln1/a;-><init>(I)V

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v0, :cond_1f

    sget-object v6, Lg1/e;->f:Lg1/e;

    invoke-interface {v0, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1f

    move v6, v5

    goto/32 :goto_20

    :cond_1f
    move v6, v4

    :goto_20
    if-eqz v6, :cond_27

    const/16 v7, 0x8

    goto/32 :goto_28

    :cond_27
    const/4 v7, 0x5

    :goto_28
    shr-int v7, v2, v7

    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    if-eqz v6, :cond_34

    move v6, v2

    goto/32 :goto_36

    :cond_34
    const/16 v6, 0xf

    :goto_36
    div-int/lit8 v8, v2, 0x2

    move v9, v4

    :goto_39
    if-ge v9, v6, :cond_f9

    add-int/lit8 v10, v9, 0x1

    div-int/lit8 v11, v10, 0x2

    and-int/lit8 v9, v9, 0x1

    if-nez v9, :cond_47

    move v9, v5

    goto/32 :goto_48

    :cond_47
    move v9, v4

    :goto_48
    if-eqz v9, :cond_4d

    goto/32 :goto_4e

    :cond_4d
    neg-int v11, v11

    :goto_4e
    mul-int/2addr v11, v7

    add-int/2addr v11, v8

    if-ltz v11, :cond_f9

    if-ge v11, v2, :cond_f9

    move-object/from16 v9, p1

    :try_start_56
    invoke-virtual {v9, v11, v3}, Lg1/c;->b(ILn1/a;)Ln1/a;

    move-result-object v3
    :try_end_5a
    .catch Lg1/m; {:try_start_56 .. :try_end_5a} :catch_ec

    move v12, v4

    :goto_5b
    const/4 v13, 0x2

    if-ge v12, v13, :cond_ec

    if-ne v12, v5, :cond_80

    invoke-virtual {v3}, Ln1/a;->p()V

    if-eqz v0, :cond_80

    sget-object v13, Lg1/e;->l:Lg1/e;

    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_80

    new-instance v14, Ljava/util/EnumMap;

    const-class v15, Lg1/e;

    invoke-direct {v14, v15}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    invoke-interface {v14, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    invoke-interface {v14, v13}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v13, p0

    move-object v0, v14

    goto/32 :goto_82

    :cond_80
    move-object/from16 v13, p0

    :goto_82
    :try_start_82
    invoke-virtual {v13, v11, v3, v0}, Lw1/r;->d(ILn1/a;Ljava/util/Map;)Lg1/q;

    move-result-object v14

    if-ne v12, v5, :cond_db

    sget-object v15, Lg1/r;->c:Lg1/r;
    :try_end_8a
    .catch Lg1/p; {:try_start_82 .. :try_end_8a} :catch_dc

    const/16 v16, 0xb4

    :try_start_8c
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v14, v15, v5}, Lg1/q;->h(Lg1/r;Ljava/lang/Object;)V

    invoke-virtual {v14}, Lg1/q;->e()[Lg1/s;

    move-result-object v5

    if-eqz v5, :cond_db

    new-instance v15, Lg1/s;
    :try_end_9b
    .catch Lg1/p; {:try_start_8c .. :try_end_9b} :catch_d3

    move-object/from16 v16, v0

    int-to-float v0, v1

    :try_start_9e
    aget-object v18, v5, v4

    invoke-virtual/range {v18 .. v18}, Lg1/s;->c()F

    move-result v18
    :try_end_a4
    .catch Lg1/p; {:try_start_9e .. :try_end_a4} :catch_d5

    sub-float v18, v0, v18

    const/high16 v19, 0x3f800000    # 1.0f

    move/from16 v20, v1

    sub-float v1, v18, v19

    :try_start_ac
    aget-object v18, v5, v4

    invoke-virtual/range {v18 .. v18}, Lg1/s;->d()F

    move-result v4

    invoke-direct {v15, v1, v4}, Lg1/s;-><init>(FF)V

    const/4 v1, 0x0

    aput-object v15, v5, v1

    new-instance v4, Lg1/s;
    :try_end_ba
    .catch Lg1/p; {:try_start_ac .. :try_end_ba} :catch_d7

    const/4 v15, 0x1

    :try_start_bb
    aget-object v17, v5, v15

    invoke-virtual/range {v17 .. v17}, Lg1/s;->c()F

    move-result v17

    sub-float v0, v0, v17

    sub-float v0, v0, v19

    aget-object v17, v5, v15

    invoke-virtual/range {v17 .. v17}, Lg1/s;->d()F

    move-result v1

    invoke-direct {v4, v0, v1}, Lg1/s;-><init>(FF)V

    aput-object v4, v5, v15
    :try_end_d0
    .catch Lg1/p; {:try_start_bb .. :try_end_d0} :catch_e1

    goto/32 :goto_db

    :catch_d3
    move-object/from16 v16, v0

    :catch_d5
    move/from16 v20, v1

    :catch_d7
    const/4 v15, 0x1

    goto/32 :goto_e1

    :cond_db
    :goto_db
    return-object v14

    :catch_dc
    move-object/from16 v16, v0

    move/from16 v20, v1

    move v15, v5

    :catch_e1
    :goto_e1
    add-int/lit8 v12, v12, 0x1

    move v5, v15

    move-object/from16 v0, v16

    move/from16 v1, v20

    const/4 v4, 0x0

    goto/32 :goto_5b

    :catch_ec
    :cond_ec
    move-object/from16 v13, p0

    move/from16 v20, v1

    move v15, v5

    move v9, v10

    move v5, v15

    move/from16 v1, v20

    const/4 v4, 0x0

    goto/32 :goto_39

    :cond_f9
    move-object/from16 v13, p0

    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object v0

    throw v0
.end method

.method protected static f([I[IF)F
    .registers 12

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    move v4, v3

    :goto_5
    if-ge v2, v0, :cond_12

    aget v5, p0, v2

    add-int/2addr v3, v5

    aget v5, p1, v2

    add-int/2addr v4, v5

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_5

    :cond_12
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge v3, v4, :cond_17

    return v2

    :cond_17
    int-to-float v3, v3

    int-to-float v4, v4

    div-float v4, v3, v4

    mul-float/2addr p2, v4

    const/4 v5, 0x0

    :goto_1d
    if-ge v1, v0, :cond_3b

    aget v6, p0, v1

    aget v7, p1, v1

    int-to-float v7, v7

    mul-float/2addr v7, v4

    int-to-float v6, v6

    cmpl-float v8, v6, v7

    if-lez v8, :cond_2e

    sub-float/2addr v6, v7

    goto/32 :goto_30

    :cond_2e
    sub-float v6, v7, v6

    :goto_30
    cmpl-float v7, v6, p2

    if-lez v7, :cond_35

    return v2

    :cond_35
    add-float/2addr v5, v6

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_1d

    :cond_3b
    div-float/2addr v5, v3

    return v5
.end method

.method protected static g(Ln1/a;I[I)V
    .registers 9

    array-length v0, p2

    const/4 v1, 0x0

    invoke-static {p2, v1, v0, v1}, Ljava/util/Arrays;->fill([IIII)V

    invoke-virtual {p0}, Ln1/a;->l()I

    move-result v2

    if-ge p1, v2, :cond_3e

    invoke-virtual {p0, p1}, Ln1/a;->g(I)Z

    move-result v3

    const/4 v4, 0x1

    xor-int/2addr v3, v4

    :goto_11
    if-ge p1, v2, :cond_2e

    invoke-virtual {p0, p1}, Ln1/a;->g(I)Z

    move-result v5

    if-eq v5, v3, :cond_21

    aget v5, p2, v1

    add-int/2addr v5, v4

    aput v5, p2, v1

    goto/32 :goto_29

    :cond_21
    add-int/lit8 v1, v1, 0x1

    if-eq v1, v0, :cond_2e

    aput v4, p2, v1

    xor-int/lit8 v3, v3, 0x1

    :goto_29
    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_11

    :cond_2e
    if-eq v1, v0, :cond_3d

    sub-int/2addr v0, v4

    if-ne v1, v0, :cond_38

    if-ne p1, v2, :cond_38

    goto/32 :goto_3d

    :cond_38
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0

    :cond_3d
    :goto_3d
    return-void

    :cond_3e
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0
.end method

.method protected static h(Ln1/a;I[I)V
    .registers 6

    array-length v0, p2

    invoke-virtual {p0, p1}, Ln1/a;->g(I)Z

    move-result v1

    :cond_5
    :goto_5
    if-lez p1, :cond_18

    if-ltz v0, :cond_18

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {p0, p1}, Ln1/a;->g(I)Z

    move-result v2

    if-eq v2, v1, :cond_5

    add-int/lit8 v0, v0, -0x1

    xor-int/lit8 v1, v1, 0x1

    goto/32 :goto_5

    :cond_18
    if-gez v0, :cond_20

    add-int/lit8 p1, p1, 0x1

    invoke-static {p0, p1, p2}, Lw1/r;->g(Ln1/a;I[I)V

    return-void

    :cond_20
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public a(Lg1/c;Ljava/util/Map;)Lg1/q;
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg1/c;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Lg1/q;"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0, p1, p2}, Lw1/r;->e(Lg1/c;Ljava/util/Map;)Lg1/q;

    move-result-object p1
    :try_end_4
    .catch Lg1/m; {:try_start_0 .. :try_end_4} :catch_5

    return-object p1

    :catch_5
    move-exception v0

    const/4 v1, 0x0

    if-eqz p2, :cond_15

    sget-object v2, Lg1/e;->f:Lg1/e;

    invoke-interface {p2, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_15

    const/4 v2, 0x1

    goto/32 :goto_16

    :cond_15
    move v2, v1

    :goto_16
    if-eqz v2, :cond_77

    invoke-virtual {p1}, Lg1/c;->e()Z

    move-result v2

    if-eqz v2, :cond_77

    invoke-virtual {p1}, Lg1/c;->f()Lg1/c;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lw1/r;->e(Lg1/c;Ljava/util/Map;)Lg1/q;

    move-result-object p2

    invoke-virtual {p2}, Lg1/q;->d()Ljava/util/Map;

    move-result-object v0

    const/16 v2, 0x10e

    if-eqz v0, :cond_43

    sget-object v3, Lg1/r;->c:Lg1/r;

    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_43

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    add-int/2addr v0, v2

    rem-int/lit16 v2, v0, 0x168

    :cond_43
    sget-object v0, Lg1/r;->c:Lg1/r;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p2, v0, v2}, Lg1/q;->h(Lg1/r;Ljava/lang/Object;)V

    invoke-virtual {p2}, Lg1/q;->e()[Lg1/s;

    move-result-object v0

    if-eqz v0, :cond_76

    invoke-virtual {p1}, Lg1/c;->c()I

    move-result p1

    :goto_56
    array-length v2, v0

    if-ge v1, v2, :cond_76

    new-instance v2, Lg1/s;

    int-to-float v3, p1

    aget-object v4, v0, v1

    invoke-virtual {v4}, Lg1/s;->d()F

    move-result v4

    sub-float/2addr v3, v4

    const/high16 v4, 0x3f800000    # 1.0f

    sub-float/2addr v3, v4

    aget-object v4, v0, v1

    invoke-virtual {v4}, Lg1/s;->c()F

    move-result v4

    invoke-direct {v2, v3, v4}, Lg1/s;-><init>(FF)V

    aput-object v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_56

    :cond_76
    return-object p2

    :cond_77
    throw v0
.end method

.method public b(Lg1/c;)Lg1/q;
    .registers 3

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lw1/r;->a(Lg1/c;Ljava/util/Map;)Lg1/q;

    move-result-object p1

    return-object p1
.end method

.method public c()V
    .registers 1

    return-void
.end method

.method public abstract d(ILn1/a;Ljava/util/Map;)Lg1/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ln1/a;",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Lg1/q;"
        }
    .end annotation
.end method
