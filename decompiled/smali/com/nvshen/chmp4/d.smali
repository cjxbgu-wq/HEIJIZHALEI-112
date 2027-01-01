.class public Lcom/nvshen/chmp4/d;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/nvshen/chmp4/d$e;,
        Lcom/nvshen/chmp4/d$f;,
        Lcom/nvshen/chmp4/d$h;,
        Lcom/nvshen/chmp4/d$g;
    }
.end annotation


# static fields
.field private static q:Lcom/nvshen/chmp4/d;


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Landroid/content/Context;

.field private d:I

.field private e:J

.field private f:I

.field private g:Ljava/lang/String;

.field private h:Landroid/app/ProgressDialog;

.field private i:I

.field private j:I

.field private k:Ljava/lang/String;

.field private l:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private m:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private n:[Ljava/lang/String;

.field private o:I

.field private p:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/nvshen/chmp4/d$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x16

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string/jumbo v0, ""

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->a:Ljava/lang/String;

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->b:Ljava/lang/String;

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const/4 v2, -0x1

    iput v2, p0, Lcom/nvshen/chmp4/d;->d:I

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Lcom/nvshen/chmp4/d;->e:J

    const/4 v2, 0x0

    iput v2, p0, Lcom/nvshen/chmp4/d;->f:I

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    iput-object v1, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    iput v2, p0, Lcom/nvshen/chmp4/d;->i:I

    const/16 v1, 0x20

    iput v1, p0, Lcom/nvshen/chmp4/d;->j:I

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->k:Ljava/lang/String;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v0, "https://kkpo.top"

    filled-new-array {v0, v0}, [Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->n:[Ljava/lang/String;

    iput v2, p0, Lcom/nvshen/chmp4/d;->o:I

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->p:Ljava/util/HashMap;

    return-void
.end method

.method public static B()Lcom/nvshen/chmp4/d;
    .registers 3

    sget-object v0, Lcom/nvshen/chmp4/d;->q:Lcom/nvshen/chmp4/d;

    if-nez v0, :cond_15

    const-class v0, Lcom/nvshen/chmp4/d;

    monitor-enter v0

    :try_start_7
    new-instance v1, Lcom/nvshen/chmp4/d;

    invoke-direct {v1}, Lcom/nvshen/chmp4/d;-><init>()V

    sput-object v1, Lcom/nvshen/chmp4/d;->q:Lcom/nvshen/chmp4/d;

    monitor-exit v0

    goto/32 :goto_15

    :catchall_12
    move-exception v1

    monitor-exit v0
    :try_end_14
    .catchall {:try_start_7 .. :try_end_14} :catchall_12

    throw v1

    :cond_15
    :goto_15
    sget-object v0, Lcom/nvshen/chmp4/d;->q:Lcom/nvshen/chmp4/d;

    return-object v0
.end method

.method private synthetic H(Lcom/nvshen/chmp4/d$f;ILjava/lang/String;)V
    .registers 7

    const/16 v0, 0xc8

    if-ne p2, v0, :cond_4e

    :try_start_4
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p3, "code"

    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p3

    if-ne p3, v0, :cond_4d

    const-string/jumbo v0, "remain"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/nvshen/chmp4/d;->d:I

    const-string/jumbo v0, "now"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/nvshen/chmp4/d;->f:I

    const-string/jumbo v0, "token"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    const-string/jumbo v0, "ns"

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/nvshen/chmp4/d;->i:I

    const-string/jumbo v0, "expiredTime"

    const-wide/16 v1, 0x0

    invoke-virtual {p2, v0, v1, v2}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J

    invoke-direct {p0}, Lcom/nvshen/chmp4/d;->N()V
    :try_end_44
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_44} :catch_47

    goto/32 :goto_4d

    :catch_47
    move-exception p2

    const/16 p3, 0x1f4

    invoke-virtual {p2}, Lorg/json/JSONException;->printStackTrace()V

    :cond_4d
    :goto_4d
    move p2, p3

    :cond_4e
    invoke-interface {p1, p2}, Lcom/nvshen/chmp4/d$f;->a(I)V

    return-void
.end method

.method private static synthetic I(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    return-void
.end method

.method private static synthetic J(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V
    .registers 2

    invoke-interface {p1}, Lcom/nvshen/chmp4/d$g;->a()V

    return-void
.end method

.method private synthetic K(Ls2/b$e;)V
    .registers 6

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->a0()V

    invoke-virtual {p1}, Ls2/b$e;->a()I

    move-result v0

    invoke-virtual {p1}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string/jumbo v3, "HOOK"

    if-eqz v2, :cond_24

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/32 :goto_f

    :cond_24
    invoke-virtual {p1}, Ls2/b$e;->b()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/32 :goto_2c

    :cond_3e
    invoke-virtual {p1}, Ls2/b$e;->a()I

    move-result p1

    if-nez p1, :cond_5a

    iget-object p1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const v0, 0x7f100089

    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object p1

    invoke-virtual {p1}, Lcom/nvshen/chmp4/k;->b()Landroid/os/IBinder;

    goto/32 :goto_75

    :cond_5a
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const v2, 0x7f100087

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    :goto_75
    return-void
.end method

.method private synthetic L(Lcom/nvshen/chmp4/d$e;ILjava/lang/String;)V
    .registers 9

    const-string/jumbo v0, "TAG"

    invoke-static {v0, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/16 v0, 0x1f4

    const/16 v1, 0xc8

    if-ne p2, v1, :cond_6e

    :try_start_c
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string/jumbo v3, "code"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    if-ne v3, v1, :cond_59

    const-string/jumbo v1, "now"

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/nvshen/chmp4/d;->f:I

    const-string/jumbo v1, "token"

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    const-string/jumbo v1, "ns"

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/nvshen/chmp4/d;->i:I

    const-string/jumbo v1, "expiredTime"

    const-wide/16 v3, 0x0

    invoke-virtual {v2, v1, v3, v4}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v3

    iput-wide v3, p0, Lcom/nvshen/chmp4/d;->e:J

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v3, 0x5

    if-le v1, v3, :cond_53

    const-string/jumbo v1, "remain"

    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/nvshen/chmp4/d;->d:I

    :cond_53
    invoke-direct {p0}, Lcom/nvshen/chmp4/d;->N()V

    goto/32 :goto_6e

    :cond_59
    const-string p2, "error"

    const-string p3, "unknow"

    invoke-virtual {v2, p2, p3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_61
    .catch Lorg/json/JSONException; {:try_start_c .. :try_end_61} :catch_65

    move-object p3, p2

    goto/32 :goto_6d

    :catch_65
    move-exception p2

    invoke-virtual {p2}, Lorg/json/JSONException;->printStackTrace()V

    invoke-virtual {p2}, Lorg/json/JSONException;->getMessage()Ljava/lang/String;

    move-result-object p3

    :goto_6d
    move p2, v0

    :cond_6e
    :goto_6e
    invoke-interface {p1, p2, p3}, Lcom/nvshen/chmp4/d$e;->a(ILjava/lang/String;)V

    return-void
.end method

.method private N()V
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->p:Ljava/util/HashMap;

    sget-object v1, Lcom/nvshen/chmp4/c;->a:Lcom/nvshen/chmp4/c;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->forEach(Ljava/util/function/BiConsumer;)V

    return-void
.end method

.method public static synthetic a(Lcom/nvshen/chmp4/d;Ls2/b$e;)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/nvshen/chmp4/d;->K(Ls2/b$e;)V

    return-void
.end method

.method public static synthetic b(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lcom/nvshen/chmp4/d;->I(Ljava/lang/StringBuffer;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$f;ILjava/lang/String;)V
    .registers 4

    invoke-direct {p0, p1, p2, p3}, Lcom/nvshen/chmp4/d;->H(Lcom/nvshen/chmp4/d$f;ILjava/lang/String;)V

    return-void
.end method

.method public static synthetic d(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/nvshen/chmp4/d;->J(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V

    return-void
.end method

.method public static synthetic e(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$e;ILjava/lang/String;)V
    .registers 4

    invoke-direct {p0, p1, p2, p3}, Lcom/nvshen/chmp4/d;->L(Lcom/nvshen/chmp4/d$e;ILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public A()Ll3/y;
    .registers 11

    new-instance v0, Ll3/y$a;

    invoke-direct {v0}, Ll3/y$a;-><init>()V

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x4

    if-le v2, v3, :cond_c0

    const-string/jumbo v2, "://"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-string/jumbo v6, ""

    if-ne v2, v3, :cond_27

    aget-object v2, v1, v5

    aget-object v1, v1, v4

    goto/32 :goto_29

    :cond_27
    move-object v1, v6

    move-object v2, v1

    :goto_29
    const-string/jumbo v7, "@"

    invoke-virtual {v1, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v7, v1

    if-ne v7, v4, :cond_39

    aget-object v1, v1, v5

    move-object v7, v6

    goto/32 :goto_45

    :cond_39
    array-length v7, v1

    if-ne v7, v3, :cond_43

    aget-object v7, v1, v5

    aget-object v1, v1, v4

    goto/32 :goto_45

    :cond_43
    move-object v1, v6

    move-object v7, v1

    :goto_45
    const-string/jumbo v8, ":"

    invoke-virtual {v7, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    array-length v9, v7

    if-ne v9, v3, :cond_56

    aget-object v9, v7, v5

    aget-object v7, v7, v4

    goto/32 :goto_58

    :cond_56
    move-object v7, v6

    move-object v9, v7

    :goto_58
    invoke-virtual {v1, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v8, v1

    if-ne v8, v4, :cond_64

    aget-object v6, v1, v5

    goto/32 :goto_6f

    :cond_64
    array-length v8, v1

    if-ne v8, v3, :cond_6f

    aget-object v6, v1, v5

    aget-object v1, v1, v4

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v5

    :cond_6f
    :goto_6f
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v3, "http"

    invoke-virtual {v1, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_92

    if-nez v5, :cond_80

    const/16 v5, 0x1f90

    :cond_80
    new-instance v1, Ljava/net/Proxy;

    sget-object v2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    new-instance v3, Ljava/net/InetSocketAddress;

    invoke-direct {v3, v6, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-direct {v1, v2, v3}, Ljava/net/Proxy;-><init>(Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V

    :goto_8c
    invoke-virtual {v0, v1}, Ll3/y$a;->H(Ljava/net/Proxy;)Ll3/y$a;

    goto/32 :goto_b2

    :cond_92
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "sock"

    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_b2

    if-nez v5, :cond_a3

    const/16 v5, 0x438

    :cond_a3
    new-instance v1, Ljava/net/Proxy;

    sget-object v2, Ljava/net/Proxy$Type;->SOCKS:Ljava/net/Proxy$Type;

    new-instance v3, Ljava/net/InetSocketAddress;

    invoke-direct {v3, v6, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-direct {v1, v2, v3}, Ljava/net/Proxy;-><init>(Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V

    goto/32 :goto_8c

    :cond_b2
    :goto_b2
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_c0

    new-instance v1, Lcom/nvshen/chmp4/d$a;

    invoke-direct {v1, p0, v9, v7}, Lcom/nvshen/chmp4/d$a;-><init>(Lcom/nvshen/chmp4/d;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ll3/y$a;->I(Ll3/b;)Ll3/y$a;

    :cond_c0
    invoke-virtual {v0}, Ll3/y$a;->a()Ll3/y;

    move-result-object v0

    return-object v0
.end method

.method public C()Ljava/lang/String;
    .registers 2

    const-string/jumbo v0, ""

    return-object v0
.end method

.method public D()I
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "rotate"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_f

    const/4 v0, 0x0

    return v0

    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0
.end method

.method public E()Ljava/lang/String;
    .registers 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "chmp4-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->s()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, "."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->F()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/nvshen/chmp4/d;->j:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public F()Ljava/lang/String;
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    :try_start_2
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_11
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_11} :catch_14

    goto/32 :goto_1b

    :catch_14
    move-exception v0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    const-string/jumbo v0, ""

    :goto_1b
    return-object v0
.end method

.method public G()Ljava/lang/String;
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "viewsize"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public M()V
    .registers 2

    iget v0, p0, Lcom/nvshen/chmp4/d;->o:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/nvshen/chmp4/d;->o:I

    return-void
.end method

.method public O(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V
    .registers 7

    const-string/jumbo v0, "http"

    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1d
    const-string/jumbo v0, "application/x-www-form-urlencoded;charset=utf-8"

    invoke-static {v0}, Ll3/x;->f(Ljava/lang/String;)Ll3/x;

    move-result-object v0

    new-instance v1, Ll3/a0$a;

    invoke-direct {v1}, Ll3/a0$a;-><init>()V

    invoke-virtual {v1, p1}, Ll3/a0$a;->p(Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    const-string/jumbo v1, "User-Agent"

    invoke-virtual {p1, v1}, Ll3/a0$a;->l(Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->E()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, Ll3/a0$a;->a(Ljava/lang/String;Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    invoke-static {v0, p2}, Ll3/b0;->c(Ll3/x;Ljava/lang/String;)Ll3/b0;

    move-result-object p2

    invoke-virtual {p1, p2}, Ll3/a0$a;->k(Ll3/b0;)Ll3/a0$a;

    move-result-object p1

    invoke-virtual {p1}, Ll3/a0$a;->b()Ll3/a0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->A()Ll3/y;

    move-result-object p2

    :try_start_4c
    invoke-virtual {p2, p1}, Ll3/y;->v(Ll3/a0;)Ll3/e;

    move-result-object p1

    new-instance p2, Lcom/nvshen/chmp4/d$c;

    invoke-direct {p2, p0, p3}, Lcom/nvshen/chmp4/d$c;-><init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$e;)V

    invoke-interface {p1, p2}, Ll3/e;->i(Ll3/f;)V
    :try_end_58
    .catch Ljava/lang/Exception; {:try_start_4c .. :try_end_58} :catch_5b

    goto/32 :goto_66

    :catch_5b
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    :goto_66
    return-void
.end method

.method public P(Ljava/lang/String;)V
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->p:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public Q()V
    .registers 7

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Ls2/b;->J()Ls2/b;

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x3

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->x()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    aput-object v0, v3, v1

    const/4 v1, 0x2

    aput-object v0, v3, v1

    const-string/jumbo v0, "%s %s/sh %s/chmp4.sh resetCamera"

    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v2, v5

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const v1, 0x7f10008c

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void
.end method

.method public R(I)V
    .registers 2

    iput p1, p0, Lcom/nvshen/chmp4/d;->j:I

    return-void
.end method

.method public S(Landroid/content/Context;)V
    .registers 2

    iput-object p1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    return-void
.end method

.method public T(Ljava/lang/String;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "flip"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public U(Ljava/lang/String;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "heightPadding"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public V(Ljava/lang/String;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "rotate"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public W(Ljava/lang/String;)V
    .registers 2

    iput-object p1, p0, Lcom/nvshen/chmp4/d;->a:Ljava/lang/String;

    return-void
.end method

.method public X(Ljava/lang/String;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "viewsize"

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public Y(Ljava/lang/String;)V
    .registers 2

    invoke-static {p1}, Lk2/o;->h(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public Z()V
    .registers 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DefaultLocale"
        }
    .end annotation

    invoke-static {}, Ls2/b;->J()Ls2/b;

    :try_start_3
    iget-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    cmp-long v0, v0, v2

    const v1, 0x7f100028

    if-gez v0, :cond_1a

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void

    :cond_1a
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0xa

    if-ge v0, v2, :cond_2e

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void

    :cond_2e
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "unkown"

    iget-object v2, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_45

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->g:Ljava/lang/String;

    :cond_45
    iget-object v2, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const v3, 0x7f100088

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/nvshen/chmp4/d;->i(Ljava/lang/String;)Landroid/app/ProgressDialog;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->x()Ljava/lang/String;

    move-result-object v2

    const-string/jumbo v3, "HOOK"

    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const-string/jumbo v3, "pgrep -f initchmp4 -L 9"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v3

    invoke-virtual {v3}, Ls2/b$d;->i()Ls2/b$e;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->w()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/nvshen/chmp4/d;->a:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    const/4 v6, 0x1

    if-ge v5, v6, :cond_79

    const-string/jumbo v4, "none"

    :cond_79
    new-array v5, v6, [Ljava/lang/String;

    const-string/jumbo v7, "%s%s/sh %s/chmp4.sh initchmp4 %d %d %s %s %s"

    const/16 v8, 0x8

    new-array v8, v8, [Ljava/lang/Object;

    const/4 v9, 0x0

    aput-object v2, v8, v9

    aput-object v0, v8, v6

    const/4 v2, 0x2

    aput-object v0, v8, v2

    const/4 v0, 0x3

    iget v2, p0, Lcom/nvshen/chmp4/d;->d:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v8, v0

    const/4 v0, 0x4

    iget v2, p0, Lcom/nvshen/chmp4/d;->f:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v8, v0

    const/4 v0, 0x5

    aput-object v1, v8, v0

    const/4 v0, 0x6

    aput-object v4, v8, v0

    const/4 v0, 0x7

    aput-object v3, v8, v0

    invoke-static {v7, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v5, v9

    invoke-static {v5}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    new-instance v1, Lr2/f;

    invoke-direct {v1, p0}, Lr2/f;-><init>(Lcom/nvshen/chmp4/d;)V

    invoke-virtual {v0, v1}, Ls2/b$d;->J(Ls2/b$f;)V
    :try_end_b7
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_b7} :catch_ba

    goto/32 :goto_be

    :catch_ba
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_be
    return-void
.end method

.method public a0()V
    .registers 2

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/app/ProgressDialog;->dismiss()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    :cond_a
    return-void
.end method

.method public b0(Lcom/nvshen/chmp4/d$e;)V
    .registers 5

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->t()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const-string/jumbo v2, "connectivity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    move-result-object v1

    if-eqz v1, :cond_33

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "&vpn="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_33
    new-instance v1, Lcom/nvshen/chmp4/a;

    invoke-direct {v1, p0, p1}, Lcom/nvshen/chmp4/a;-><init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$e;)V

    const-string/jumbo p1, "/camera/device"

    invoke-virtual {p0, p1, v0, v1}, Lcom/nvshen/chmp4/d;->O(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V

    return-void
.end method

.method public f(Ljava/lang/String;Lcom/nvshen/chmp4/d$f;)V
    .registers 5

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->t()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "&code="

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/nvshen/chmp4/b;

    invoke-direct {v0, p0, p2}, Lcom/nvshen/chmp4/b;-><init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$f;)V

    const-string/jumbo p2, "/camera/useTimeCode"

    invoke-virtual {p0, p2, p1, v0}, Lcom/nvshen/chmp4/d;->O(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V

    return-void
.end method

.method public g(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->p:Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public i(Ljava/lang/String;)Landroid/app/ProgressDialog;
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    if-nez v0, :cond_16

    new-instance v0, Landroid/app/ProgressDialog;

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setCanceledOnTouchOutside(Z)V

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setCancelable(Z)V

    :cond_16
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    invoke-virtual {v0, p1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    invoke-virtual {p1}, Landroid/app/ProgressDialog;->isShowing()Z

    move-result p1

    if-nez p1, :cond_28

    iget-object p1, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    invoke-virtual {p1}, Landroid/app/ProgressDialog;->show()V

    :cond_28
    iget-object p1, p0, Lcom/nvshen/chmp4/d;->h:Landroid/app/ProgressDialog;

    return-object p1
.end method

.method public j(Ljava/lang/String;)I
    .registers 8

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x4

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->x()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    aput-object v0, v3, v1

    const/4 v1, 0x2

    aput-object v0, v3, v1

    const/4 v0, 0x3

    aput-object p1, v3, v0

    const-string/jumbo p1, "%s %s/sh %s/chmp4.sh testmp4 %s"

    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    aput-object p1, v2, v5

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$e;->a()I

    move-result p1

    return p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$h;)V
    .registers 6

    new-instance v0, Ll3/a0$a;

    invoke-direct {v0}, Ll3/a0$a;-><init>()V

    invoke-virtual {v0, p1}, Ll3/a0$a;->p(Ljava/lang/String;)Ll3/a0$a;

    move-result-object v0

    invoke-virtual {v0}, Ll3/a0$a;->b()Ll3/a0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->A()Ll3/y;

    move-result-object v1

    :try_start_11
    invoke-virtual {v1, v0}, Ll3/y;->v(Ll3/a0;)Ll3/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/d$d;

    invoke-direct {v1, p0, p3, p1, p2}, Lcom/nvshen/chmp4/d$d;-><init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$h;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ll3/e;->i(Ll3/f;)V
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_1d} :catch_20

    goto/32 :goto_24

    :catch_20
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_24
    return-void
.end method

.method public l(Ljava/lang/String;)I
    .registers 8

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x4

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->x()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v3, v5

    aput-object v0, v3, v1

    const/4 v1, 0x2

    aput-object v0, v3, v1

    const/4 v0, 0x3

    aput-object p1, v3, v0

    const-string/jumbo p1, "%s %s/sh %s/chmp4.sh %s"

    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    aput-object p1, v2, v5

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$e;->a()I

    move-result p1

    return p1
.end method

.method public m()Ljava/util/List;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-static {}, Ls2/b;->J()Ls2/b;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string/jumbo v1, "find /sdcard/DCIM/ -iname \"*.mp4\""

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1, v0}, Ls2/b$d;->K(Ljava/util/List;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1}, Ls2/b$d;->i()Ls2/b$e;

    const-string/jumbo v1, "find /sdcard/Movies/ -iname \"*.mp4\""

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1, v0}, Ls2/b$d;->K(Ljava/util/List;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1}, Ls2/b$d;->i()Ls2/b$e;

    return-object v0
.end method

.method public n(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V
    .registers 6

    const-string/jumbo v0, "http"

    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1d
    new-instance v0, Ll3/a0$a;

    invoke-direct {v0}, Ll3/a0$a;-><init>()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo p1, "?"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ll3/a0$a;->p(Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    const-string/jumbo p2, "User-Agent"

    invoke-virtual {p1, p2}, Ll3/a0$a;->l(Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->E()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Ll3/a0$a;->a(Ljava/lang/String;Ljava/lang/String;)Ll3/a0$a;

    move-result-object p1

    invoke-virtual {p1}, Ll3/a0$a;->b()Ll3/a0;

    move-result-object p1

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->A()Ll3/y;

    move-result-object p2

    :try_start_52
    invoke-virtual {p2, p1}, Ll3/y;->v(Ll3/a0;)Ll3/e;

    move-result-object p1

    new-instance p2, Lcom/nvshen/chmp4/d$b;

    invoke-direct {p2, p0, p3}, Lcom/nvshen/chmp4/d$b;-><init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$e;)V

    invoke-interface {p1, p2}, Ll3/e;->i(Ll3/f;)V
    :try_end_5e
    .catch Ljava/lang/Exception; {:try_start_52 .. :try_end_5e} :catch_61

    goto/32 :goto_81

    :catch_61
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo p3, "Exception:"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "HOOK"

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_81
    return-void
.end method

.method public o()Ljava/lang/String;
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->n:[Ljava/lang/String;

    iget v1, p0, Lcom/nvshen/chmp4/d;->o:I

    array-length v2, v0

    rem-int/2addr v1, v2

    aget-object v0, v0, v1

    return-object v0
.end method

.method public p()Ljava/lang/String;
    .registers 9

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    const-string/jumbo v1, "nservice"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_14

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_14

    return-object v0

    :cond_14
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string/jumbo v3, "s"

    const-string/jumbo v4, ""

    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_31

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :cond_31
    new-instance v4, Ljava/util/Random;

    invoke-direct {v4}, Ljava/util/Random;-><init>()V

    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5}, Ljava/lang/StringBuffer;-><init>()V

    :goto_3b
    const/16 v6, 0x8

    if-ge v2, v6, :cond_54

    const/16 v6, 0x3e

    invoke-virtual {v4, v6}, Ljava/util/Random;->nextInt(I)I

    move-result v6

    const-string/jumbo v7, "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"

    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_3b

    :cond_54
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v4, "A"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v2
.end method

.method public q()I
    .registers 2

    iget v0, p0, Lcom/nvshen/chmp4/d;->j:I

    return v0
.end method

.method public r()Landroid/content/Context;
    .registers 2

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    return-object v0
.end method

.method public s()Ljava/lang/String;
    .registers 8

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->k:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->k:Ljava/lang/String;

    return-object v0

    :cond_b
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x2

    new-array v4, v3, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v0, v4, v5

    aput-object v0, v4, v1

    const-string/jumbo v6, "%s/sh %s/chmp4.sh getDeviceId"

    invoke-static {v6, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v5

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v2

    invoke-virtual {v2}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object v2

    invoke-virtual {v2}, Ls2/b$e;->a()I

    move-result v4

    if-eqz v4, :cond_53

    new-array v2, v1, [Ljava/lang/String;

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v0, v3, v5

    aput-object v0, v3, v1

    const-string/jumbo v0, "chmod 777 %s/sh"

    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v2, v5

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    const-string/jumbo v0, ""

    return-object v0

    :cond_53
    invoke-virtual {v2}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcom/nvshen/chmp4/d;->k:Ljava/lang/String;

    return-object v0
.end method

.method public t()Ljava/lang/String;
    .registers 6

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    aput-object v0, v3, v1

    const-string/jumbo v0, "%s/sh %s/chmp4.sh getDeviceInfo"

    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v2, v4

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public u(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method public v()J
    .registers 3

    iget-wide v0, p0, Lcom/nvshen/chmp4/d;->e:J

    return-wide v0
.end method

.method public w()Ljava/lang/String;
    .registers 6

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->D()I

    move-result v0

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->y()I

    move-result v1

    const/4 v2, 0x1

    const-string/jumbo v3, ""

    if-ne v0, v2, :cond_20

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v3, ",transpose=2"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_20
    const/4 v4, 0x2

    if-ne v0, v4, :cond_35

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v3, ",transpose=1"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_35
    if-ne v1, v2, :cond_49

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, ",hflip"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_49
    if-ne v1, v4, :cond_5d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, ",vflip"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_5d
    return-object v3
.end method

.method public x()Ljava/lang/String;
    .registers 4

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1a

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    const-string/jumbo v2, "http_proxy"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    const-string/jumbo v2, "https_proxy"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1a
    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    const-string/jumbo v1, "policybin"

    const-string/jumbo v2, "supolicy"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/d;->E()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "MYUA"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v0, p0, Lcom/nvshen/chmp4/d;->o:I

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->n:[Ljava/lang/String;

    array-length v1, v1

    rem-int/2addr v0, v1

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v0, ""

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v2, "URLINDEX"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    iget-object v1, p0, Lcom/nvshen/chmp4/d;->l:Ljava/util/HashMap;

    new-instance v2, Lr2/e;

    invoke-direct {v2, v0}, Lr2/e;-><init>(Ljava/lang/StringBuffer;)V

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->forEach(Ljava/util/function/BiConsumer;)V

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public y()I
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "flip"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_f

    const/4 v0, 0x0

    return v0

    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0
.end method

.method public z()I
    .registers 3

    iget-object v0, p0, Lcom/nvshen/chmp4/d;->m:Ljava/util/HashMap;

    const-string/jumbo v1, "heightPadding"

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_f

    const/4 v0, 0x0

    return v0

    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0
.end method
