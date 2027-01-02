.class public final synthetic Lcom/nvshen/chmp4/c;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/util/function/BiConsumer;


# static fields
.field public static final synthetic a:Lcom/nvshen/chmp4/c;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x1c

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    new-instance v0, Lcom/nvshen/chmp4/c;

    invoke-direct {v0}, Lcom/nvshen/chmp4/c;-><init>()V

    sput-object v0, Lcom/nvshen/chmp4/c;->a:Lcom/nvshen/chmp4/c;

    return-void
.end method

.method private synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3

    check-cast p1, Ljava/lang/String;

    check-cast p2, Lcom/nvshen/chmp4/d$g;

    invoke-static {p1, p2}, Lcom/nvshen/chmp4/d;->d(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V

    return-void
.end method
