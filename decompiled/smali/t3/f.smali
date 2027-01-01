.class public final Lt3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt3/f;

.field public static final b:Lb4/g;

.field private static final c:[Ljava/lang/String;

.field private static final d:[Ljava/lang/String;

.field private static final e:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 16

    new-instance v0, Lt3/f;

    invoke-direct {v0}, Lt3/f;-><init>()V

    sput-object v0, Lt3/f;->a:Lt3/f;

    sget-object v0, Lb4/g;->e:Lb4/g$a;

    const-string/jumbo v1, "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n"

    invoke-virtual {v0, v1}, Lb4/g$a;->c(Ljava/lang/String;)Lb4/g;

    move-result-object v0

    sput-object v0, Lt3/f;->b:Lb4/g;

    const-string/jumbo v1, "DATA"

    const-string/jumbo v2, "HEADERS"

    const-string/jumbo v3, "PRIORITY"

    const-string/jumbo v4, "RST_STREAM"

    const-string/jumbo v5, "SETTINGS"

    const-string/jumbo v6, "PUSH_PROMISE"

    const-string/jumbo v7, "PING"

    const-string/jumbo v8, "GOAWAY"

    const-string/jumbo v9, "WINDOW_UPDATE"

    const-string/jumbo v10, "CONTINUATION"

    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lt3/f;->c:[Ljava/lang/String;

    const/16 v0, 0x40

    new-array v0, v0, [Ljava/lang/String;

    sput-object v0, Lt3/f;->d:[Ljava/lang/String;

    const/16 v0, 0x100

    new-array v1, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    move v3, v2

    :goto_42
    const/4 v4, 0x1

    if-ge v3, v0, :cond_6c

    new-array v4, v4, [Ljava/lang/Object;

    invoke-static {v3}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    move-result-object v5

    const-string/jumbo v6, "toBinaryString(...)"

    invoke-static {v5, v6}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    aput-object v5, v4, v2

    const-string/jumbo v5, "%8s"

    invoke-static {v5, v4}, Lm3/s;->h(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    const/16 v7, 0x20

    const/16 v8, 0x30

    const/4 v9, 0x0

    const/4 v10, 0x4

    const/4 v11, 0x0

    invoke-static/range {v6 .. v11}, Lj3/l;->s(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_42

    :cond_6c
    sput-object v1, Lt3/f;->e:[Ljava/lang/String;

    sget-object v0, Lt3/f;->d:[Ljava/lang/String;

    const-string/jumbo v1, ""

    aput-object v1, v0, v2

    const-string/jumbo v1, "END_STREAM"

    aput-object v1, v0, v4

    new-array v1, v4, [I

    aput v4, v1, v2

    const-string/jumbo v3, "PADDED"

    const/16 v5, 0x8

    aput-object v3, v0, v5

    move v0, v2

    :goto_86
    const-string/jumbo v3, "|PADDED"

    if-ge v0, v4, :cond_a9

    aget v6, v1, v0

    sget-object v7, Lt3/f;->d:[Ljava/lang/String;

    or-int/lit8 v8, v6, 0x8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v6, v7, v6

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v7, v8

    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_86

    :cond_a9
    sget-object v0, Lt3/f;->d:[Ljava/lang/String;

    const/4 v6, 0x4

    const-string/jumbo v7, "END_HEADERS"

    aput-object v7, v0, v6

    const/16 v6, 0x20

    const-string/jumbo v7, "PRIORITY"

    aput-object v7, v0, v6

    const/16 v6, 0x24

    const-string/jumbo v7, "END_HEADERS|PRIORITY"

    aput-object v7, v0, v6

    const/4 v0, 0x3

    new-array v6, v0, [I

    fill-array-data v6, :array_12a

    move v7, v2

    :goto_c6
    if-ge v7, v0, :cond_113

    aget v8, v6, v7

    move v9, v2

    :goto_cb
    if-ge v9, v4, :cond_10e

    aget v10, v1, v9

    sget-object v11, Lt3/f;->d:[Ljava/lang/String;

    or-int v12, v10, v8

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v14, v11, v10

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v14, 0x7c

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    aget-object v15, v11, v8

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    aput-object v13, v11, v12

    or-int/2addr v12, v5

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v10, v11, v10

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    aget-object v10, v11, v8

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    aput-object v10, v11, v12

    add-int/lit8 v9, v9, 0x1

    goto/32 :goto_cb

    :cond_10e
    add-int/lit8 v7, v7, 0x1

    goto/32 :goto_c6

    :cond_113
    sget-object v0, Lt3/f;->d:[Ljava/lang/String;

    array-length v0, v0

    :goto_116
    if-ge v2, v0, :cond_129

    sget-object v1, Lt3/f;->d:[Ljava/lang/String;

    aget-object v3, v1, v2

    if-nez v3, :cond_124

    sget-object v3, Lt3/f;->e:[Ljava/lang/String;

    aget-object v3, v3, v2

    aput-object v3, v1, v2

    :cond_124
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_116

    :cond_129
    return-void

    :array_12a
    .array-data 4
        0x4
        0x20
        0x24
    .end array-data
.end method

.method private constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(II)Ljava/lang/String;
    .registers 10

    if-nez p2, :cond_5

    const-string p1, ""

    return-object p1

    :cond_5
    const/4 v0, 0x2

    if-eq p1, v0, :cond_61

    const/4 v0, 0x3

    if-eq p1, v0, :cond_61

    const/4 v0, 0x4

    if-eq p1, v0, :cond_54

    const/4 v0, 0x6

    if-eq p1, v0, :cond_54

    const/4 v0, 0x7

    if-eq p1, v0, :cond_61

    const/16 v0, 0x8

    if-eq p1, v0, :cond_61

    sget-object v0, Lt3/f;->d:[Ljava/lang/String;

    array-length v1, v0

    if-ge p2, v1, :cond_25

    aget-object v0, v0, p2

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    goto/32 :goto_29

    :cond_25
    sget-object v0, Lt3/f;->e:[Ljava/lang/String;

    aget-object v0, v0, p2

    :goto_29
    move-object v1, v0

    const/4 v0, 0x5

    if-ne p1, v0, :cond_41

    and-int/lit8 v0, p2, 0x4

    if-eqz v0, :cond_41

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    const-string/jumbo v2, "HEADERS"

    const-string/jumbo v3, "PUSH_PROMISE"

    :goto_3a
    invoke-static/range {v1 .. v6}, Lj3/l;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    goto/32 :goto_53

    :cond_41
    if-nez p1, :cond_53

    and-int/lit8 p1, p2, 0x20

    if-eqz p1, :cond_53

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    const-string/jumbo v2, "PRIORITY"

    const-string/jumbo v3, "COMPRESSED"

    goto/32 :goto_3a

    :cond_53
    :goto_53
    return-object v1

    :cond_54
    const/4 p1, 0x1

    if-ne p2, p1, :cond_5c

    const-string p1, "ACK"

    goto/32 :goto_60

    :cond_5c
    sget-object p1, Lt3/f;->e:[Ljava/lang/String;

    aget-object p1, p1, p2

    :goto_60
    return-object p1

    :cond_61
    sget-object p1, Lt3/f;->e:[Ljava/lang/String;

    aget-object p1, p1, p2

    return-object p1
.end method

.method public final b(I)Ljava/lang/String;
    .registers 4

    sget-object v0, Lt3/f;->c:[Ljava/lang/String;

    array-length v1, v0

    if-ge p1, v1, :cond_a

    aget-object p1, v0, p1

    goto/32 :goto_1a

    :cond_a
    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    aput-object p1, v0, v1

    const-string p1, "0x%02x"

    invoke-static {p1, v0}, Lm3/s;->h(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_1a
    return-object p1
.end method

.method public final c(ZIIII)Ljava/lang/String;
    .registers 8

    invoke-virtual {p0, p4}, Lt3/f;->b(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p4, p5}, Lt3/f;->a(II)Ljava/lang/String;

    move-result-object p4

    if-eqz p1, :cond_f

    const-string p1, "<<"

    goto/32 :goto_11

    :cond_f
    const-string p1, ">>"

    :goto_11
    const/4 p5, 0x5

    new-array p5, p5, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, p5, v1

    const/4 p1, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p5, p1

    const/4 p1, 0x2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p5, p1

    const/4 p1, 0x3

    aput-object v0, p5, p1

    const/4 p1, 0x4

    aput-object p4, p5, p1

    const-string p1, "%s 0x%08x %5d %-13s %s"

    invoke-static {p1, p5}, Lm3/s;->h(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final d(ZIIJ)Ljava/lang/String;
    .registers 9

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Lt3/f;->b(I)Ljava/lang/String;

    move-result-object v0

    if-eqz p1, :cond_d

    const-string p1, "<<"

    goto/32 :goto_f

    :cond_d
    const-string p1, ">>"

    :goto_f
    const/4 v1, 0x5

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 p1, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, p1

    const/4 p1, 0x2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v1, p1

    const/4 p1, 0x3

    aput-object v0, v1, p1

    const/4 p1, 0x4

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    aput-object p2, v1, p1

    const-string p1, "%s 0x%08x %5d %-13s %d"

    invoke-static {p1, v1}, Lm3/s;->h(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
