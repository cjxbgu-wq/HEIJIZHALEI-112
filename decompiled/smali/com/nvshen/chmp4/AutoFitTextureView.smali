.class public Lcom/nvshen/chmp4/AutoFitTextureView;
.super Landroid/view/TextureView;


# instance fields
.field private b:I

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x4

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lcom/nvshen/chmp4/AutoFitTextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 4

    invoke-direct {p0, p1, p2, p3}, Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->b:I

    iput p1, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->c:I

    return-void
.end method


# virtual methods
.method public a(II)V
    .registers 3

    if-ltz p1, :cond_c

    if-ltz p2, :cond_c

    iput p1, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->b:I

    iput p2, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->c:I

    invoke-virtual {p0}, Landroid/view/TextureView;->requestLayout()V

    return-void

    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string/jumbo p2, "Size cannot be negative."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method protected onMeasure(II)V
    .registers 6

    invoke-super {p0, p1, p2}, Landroid/view/TextureView;->onMeasure(II)V

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    iget v0, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->b:I

    if-eqz v0, :cond_2b

    iget v1, p0, Lcom/nvshen/chmp4/AutoFitTextureView;->c:I

    if-nez v1, :cond_16

    goto/32 :goto_2b

    :cond_16
    mul-int v2, p2, v0

    div-int/2addr v2, v1

    if-ge p1, v2, :cond_23

    mul-int/2addr v1, p1

    div-int/2addr v1, v0

    invoke-virtual {p0, p1, v1}, Landroid/view/TextureView;->setMeasuredDimension(II)V

    goto/32 :goto_2e

    :cond_23
    mul-int/2addr v0, p2

    div-int/2addr v0, v1

    invoke-virtual {p0, v0, p2}, Landroid/view/TextureView;->setMeasuredDimension(II)V

    goto/32 :goto_2e

    :cond_2b
    :goto_2b
    invoke-virtual {p0, p1, p2}, Landroid/view/TextureView;->setMeasuredDimension(II)V

    :goto_2e
    return-void
.end method
