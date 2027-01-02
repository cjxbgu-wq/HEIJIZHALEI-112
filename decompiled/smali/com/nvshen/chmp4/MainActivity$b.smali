.class Lcom/nvshen/chmp4/MainActivity$b;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/MainActivity;->O(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/nvshen/chmp4/d;

.field final synthetic c:I

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:I

.field final synthetic f:Lcom/nvshen/chmp4/MainActivity;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x33

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;ILjava/lang/String;I)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/MainActivity$b;->f:Lcom/nvshen/chmp4/MainActivity;

    iput-object p2, p0, Lcom/nvshen/chmp4/MainActivity$b;->b:Lcom/nvshen/chmp4/d;

    iput p3, p0, Lcom/nvshen/chmp4/MainActivity$b;->c:I

    iput-object p4, p0, Lcom/nvshen/chmp4/MainActivity$b;->d:Ljava/lang/String;

    iput p5, p0, Lcom/nvshen/chmp4/MainActivity$b;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$b;->b:Lcom/nvshen/chmp4/d;

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->a0()V

    iget v0, p0, Lcom/nvshen/chmp4/MainActivity$b;->c:I

    const/16 v1, 0xc8

    if-eq v0, v1, :cond_1d

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->M()V

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$b;->f:Lcom/nvshen/chmp4/MainActivity;

    iget-object v1, p0, Lcom/nvshen/chmp4/MainActivity$b;->d:Ljava/lang/String;

    iget v2, p0, Lcom/nvshen/chmp4/MainActivity$b;->e:I

    add-int/lit8 v2, v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/nvshen/chmp4/MainActivity;->L(Lcom/nvshen/chmp4/MainActivity;Ljava/lang/String;I)V

    :cond_1d
    return-void
.end method
