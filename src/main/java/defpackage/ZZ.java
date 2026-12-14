package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.getmaya.android.R;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class ZZ extends CN {
    public InterfaceC0035Ai0 R;
    public WZ S;
    public final View T;
    public final TZ U;
    public final int V;

    /* JADX WARN: Illegal instructions before constructor call */
    public ZZ(InterfaceC0035Ai0 interfaceC0035Ai0, WZ wz, View view, EnumC8144uI0 enumC8144uI0, GY gy, UUID uuid) {
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT < 31) {
            wz.getClass();
        }
        super(new ContextThemeWrapper(context, R.style.DialogWindowTheme));
        this.R = interfaceC0035Ai0;
        this.S = wz;
        this.T = view;
        float f = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        this.V = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.S.getClass();
        Bg3.g(window, true);
        TZ tz = new TZ(getContext(), window);
        tz.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        tz.setClipChildren(false);
        tz.setElevation(gy.C(f));
        tz.setOutlineProvider(new YZ(0));
        this.U = tz;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            g(viewGroup);
        }
        setContentView(tz);
        AbstractC8244uf3.d(tz, AbstractC8244uf3.a(view));
        AbstractC9048xf3.i(tz, AbstractC9048xf3.f(view));
        AbstractC8780wf3.c(tz, AbstractC8780wf3.b(view));
        h(this.R, this.S, enumC8144uI0);
        U73.a(this.Q, this, new C2081Ua(this, 1));
    }

    public static final void g(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof TZ) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                g(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void h(InterfaceC0035Ai0 interfaceC0035Ai0, WZ wz, EnumC8144uI0 enumC8144uI0) {
        Window window;
        Window window2;
        this.R = interfaceC0035Ai0;
        this.S = wz;
        wz.getClass();
        boolean zB = AbstractC4208fc.b(this.T);
        int i = 1;
        int iC = AbstractC0094Ax.C(1);
        if (iC != 0) {
            if (iC == 1) {
                zB = true;
            } else {
                if (iC != 2) {
                    throw new C6288nN();
                }
                zB = false;
            }
        }
        getWindow().setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal = enumC8144uI0.ordinal();
        if (iOrdinal == 0) {
            i = 0;
        } else if (iOrdinal != 1) {
            throw new C6288nN();
        }
        TZ tz = this.U;
        tz.setLayoutDirection(i);
        boolean z = wz.c;
        if (z && !tz.b0 && (window2 = getWindow()) != null) {
            window2.setLayout(-2, -2);
        }
        tz.b0 = z;
        if (Build.VERSION.SDK_INT >= 31 || (window = getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(this.V);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.S.b) {
            this.R.a();
        }
        return zOnTouchEvent;
    }
}
