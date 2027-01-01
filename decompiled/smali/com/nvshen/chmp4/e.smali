.class public final synthetic Lcom/nvshen/chmp4/e;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/nvshen/chmp4/d$e;


# instance fields
.field public final synthetic a:Lcom/nvshen/chmp4/MainActivity;

.field public final synthetic b:Lcom/nvshen/chmp4/d;

.field public final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x18

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;I)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/nvshen/chmp4/e;->a:Lcom/nvshen/chmp4/MainActivity;

    iput-object p2, p0, Lcom/nvshen/chmp4/e;->b:Lcom/nvshen/chmp4/d;

    iput p3, p0, Lcom/nvshen/chmp4/e;->c:I

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;)V
    .registers 6

    iget-object v0, p0, Lcom/nvshen/chmp4/e;->a:Lcom/nvshen/chmp4/MainActivity;

    iget-object v1, p0, Lcom/nvshen/chmp4/e;->b:Lcom/nvshen/chmp4/d;

    iget v2, p0, Lcom/nvshen/chmp4/e;->c:I

    invoke-static {v0, v1, v2, p1, p2}, Lcom/nvshen/chmp4/MainActivity;->J(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V

    return-void
.end method
