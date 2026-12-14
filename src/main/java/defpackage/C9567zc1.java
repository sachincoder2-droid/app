package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;

/* JADX INFO: renamed from: zc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9567zc1 extends GLSurfaceView {
    public final /* synthetic */ C2195Vc1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9567zc1(C2195Vc1 c2195Vc1, Context context) {
        super(context);
        this.O = c2195Vc1;
    }

    public final void a() {
        onDetachedFromWindow();
    }

    @Override // android.view.SurfaceView
    public final SurfaceHolder getHolder() {
        return this.O.getSurfaceHolder();
    }
}
