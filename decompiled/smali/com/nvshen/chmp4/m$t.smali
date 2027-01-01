.class Lcom/nvshen/chmp4/m$t;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/m;->u1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/nvshen/chmp4/m;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x1b

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/m;)V
    .registers 2

    iput-object p1, p0, Lcom/nvshen/chmp4/m$t;->a:Lcom/nvshen/chmp4/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .registers 3

    sget-object p1, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    if-eqz p2, :cond_14

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Ln2/e;->e()V

    const/4 p1, 0x0

    sput-object p1, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    :cond_c
    iget-object p1, p0, Lcom/nvshen/chmp4/m$t;->a:Lcom/nvshen/chmp4/m;

    invoke-virtual {p1}, Lcom/nvshen/chmp4/m;->s1()V

    goto/32 :goto_19

    :cond_14
    if-eqz p1, :cond_19

    invoke-virtual {p1}, Ln2/e;->e()V

    :cond_19
    :goto_19
    return-void
.end method
