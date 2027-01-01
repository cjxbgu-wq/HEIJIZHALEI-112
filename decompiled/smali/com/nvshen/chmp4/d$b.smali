.class Lcom/nvshen/chmp4/d$b;
.super Ljava/lang/Object;

# interfaces
.implements Ll3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/d;->n(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/nvshen/chmp4/d$e;

.field final synthetic b:Lcom/nvshen/chmp4/d;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x2b

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$e;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/d$b;->b:Lcom/nvshen/chmp4/d;

    iput-object p2, p0, Lcom/nvshen/chmp4/d$b;->a:Lcom/nvshen/chmp4/d$e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ll3/e;Ll3/c0;)V
    .registers 4

    invoke-virtual {p2}, Ll3/c0;->M()I

    move-result p1

    const/16 v0, 0xc8

    if-eq p1, v0, :cond_18

    iget-object p1, p0, Lcom/nvshen/chmp4/d$b;->a:Lcom/nvshen/chmp4/d$e;

    const/16 v0, 0x1f4

    :goto_c
    invoke-virtual {p2}, Ll3/c0;->I()Ll3/d0;

    move-result-object p2

    invoke-virtual {p2}, Ll3/d0;->M()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Lcom/nvshen/chmp4/d$e;->a(ILjava/lang/String;)V

    return-void

    :cond_18
    iget-object p1, p0, Lcom/nvshen/chmp4/d$b;->a:Lcom/nvshen/chmp4/d$e;

    goto/32 :goto_c
.end method

.method public b(Ll3/e;Ljava/io/IOException;)V
    .registers 4

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "onFailure:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo v0, "HOOK"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/nvshen/chmp4/d$b;->a:Lcom/nvshen/chmp4/d$e;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p2

    const/16 v0, 0x1f4

    invoke-interface {p1, v0, p2}, Lcom/nvshen/chmp4/d$e;->a(ILjava/lang/String;)V

    return-void
.end method
