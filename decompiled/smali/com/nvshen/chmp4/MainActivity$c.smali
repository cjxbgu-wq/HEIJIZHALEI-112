.class Lcom/nvshen/chmp4/MainActivity$c;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/ashokvarma/bottomnavigation/BottomNavigationBar$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/MainActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/fragment/app/i;

.field final synthetic b:Lcom/nvshen/chmp4/MainActivity;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x32

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/MainActivity;Landroidx/fragment/app/i;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/MainActivity$c;->b:Lcom/nvshen/chmp4/MainActivity;

    iput-object p2, p0, Lcom/nvshen/chmp4/MainActivity$c;->a:Landroidx/fragment/app/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .registers 5

    iget-object v0, p0, Lcom/nvshen/chmp4/MainActivity$c;->a:Landroidx/fragment/app/i;

    invoke-virtual {v0}, Landroidx/fragment/app/i;->a()Landroidx/fragment/app/n;

    move-result-object v0

    const v1, 0x7f0900b5

    if-eqz p1, :cond_2a

    const/4 v2, 0x1

    if-eq p1, v2, :cond_1f

    const/4 v2, 0x2

    if-eq p1, v2, :cond_14

    goto/32 :goto_39

    :cond_14
    new-instance p1, Lcom/nvshen/chmp4/m;

    invoke-direct {p1}, Lcom/nvshen/chmp4/m;-><init>()V

    const-string/jumbo v2, "settings"

    goto/32 :goto_32

    :cond_1f
    new-instance p1, Lr2/a;

    invoke-direct {p1}, Lr2/a;-><init>()V

    const-string/jumbo v2, "preview"

    goto/32 :goto_32

    :cond_2a
    new-instance p1, Lr2/g;

    invoke-direct {p1}, Lr2/g;-><init>()V

    const-string/jumbo v2, "index"

    :goto_32
    invoke-virtual {v0, v1, p1, v2}, Landroidx/fragment/app/n;->h(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/n;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/fragment/app/n;->d()I

    :goto_39
    return-void
.end method

.method public b(I)V
    .registers 2

    return-void
.end method

.method public c(I)V
    .registers 2

    return-void
.end method
