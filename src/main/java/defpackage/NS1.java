package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
public abstract class NS1 {
    public RenderEffect a;

    public final RenderEffect a() {
        RenderEffect renderEffect = this.a;
        if (renderEffect != null) {
            return renderEffect;
        }
        C2353Wq c2353Wq = (C2353Wq) this;
        RenderEffect renderEffectA = OS1.a.a(null, c2353Wq.b, c2353Wq.c, c2353Wq.d);
        this.a = renderEffectA;
        return renderEffectA;
    }
}
