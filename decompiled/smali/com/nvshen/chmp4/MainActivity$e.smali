.class Lcom/nvshen/chmp4/MainActivity$e;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/MainActivity;->S(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:Landroid/app/ProgressDialog;

.field final synthetic d:Lcom/nvshen/chmp4/d;

.field final synthetic e:I

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Lcom/nvshen/chmp4/MainActivity;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x30

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/MainActivity;ILandroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;ILjava/lang/String;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/MainActivity$e;->g:Lcom/nvshen/chmp4/MainActivity;

    iput p2, p0, Lcom/nvshen/chmp4/MainActivity$e;->b:I

    iput-object p3, p0, Lcom/nvshen/chmp4/MainActivity$e;->c:Landroid/app/ProgressDialog;

    iput-object p4, p0, Lcom/nvshen/chmp4/MainActivity$e;->d:Lcom/nvshen/chmp4/d;

    iput p5, p0, Lcom/nvshen/chmp4/MainActivity$e;->e:I

    iput-object p6, p0, Lcom/nvshen/chmp4/MainActivity$e;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroid/app/ProgressDialog;Ls2/b$e;)V
    .registers 2

    invoke-static {p0, p1}, Lcom/nvshen/chmp4/MainActivity$e;->b(Landroid/app/ProgressDialog;Ls2/b$e;)V

    return-void
.end method

.method private static synthetic b(Landroid/app/ProgressDialog;Ls2/b$e;)V
    .registers 2

    invoke-virtual {p0}, Landroid/app/ProgressDialog;->dismiss()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    iget v0, p0, Lcom/nvshen/chmp4/MainActivity$e;->b:I

    const/16 v1, 0x1f4

    if-ne v0, v1, :cond_1a

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$e;->c:Landroid/app/ProgressDialog;

    invoke-virtual {v0}, Landroid/app/ProgressDialog;->dismiss()V

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$e;->d:Lcom/nvshen/chmp4/d;

    iget-object v1, p0, Lcom/nvshen/chmp4/MainActivity$e;->g:Lcom/nvshen/chmp4/MainActivity;

    const v2, 0x7f10001c

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void

    :cond_1a
    const/16 v1, 0xc9

    if-ne v0, v1, :cond_28

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$e;->c:Landroid/app/ProgressDialog;

    iget v1, p0, Lcom/nvshen/chmp4/MainActivity$e;->e:I

    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setProgress(I)V

    goto/32 :goto_5e

    :cond_28
    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$e;->c:Landroid/app/ProgressDialog;

    iget-object v1, p0, Lcom/nvshen/chmp4/MainActivity$e;->g:Lcom/nvshen/chmp4/MainActivity;

    const v2, 0x7f10001d

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "pm install -t "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/nvshen/chmp4/MainActivity$e;->f:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-static {v0}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/MainActivity$e;->c:Landroid/app/ProgressDialog;

    new-instance v2, Lcom/nvshen/chmp4/h;

    invoke-direct {v2, v1}, Lcom/nvshen/chmp4/h;-><init>(Landroid/app/ProgressDialog;)V

    invoke-virtual {v0, v2}, Ls2/b$d;->J(Ls2/b$f;)V

    :goto_5e
    return-void
.end method
