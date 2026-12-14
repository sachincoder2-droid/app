package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.getmaya.android.R;
import java.util.UUID;

/* JADX INFO: renamed from: wh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC8788wh1 extends CN {
    public InterfaceC0035Ai0 R;
    public C1487Oh1 S;
    public final View T;
    public final C8252uh1 U;

    public DialogC8788wh1(InterfaceC0035Ai0 interfaceC0035Ai0, C1487Oh1 c1487Oh1, View view, EnumC8144uI0 enumC8144uI0, GY gy, UUID uuid, C2505Yc c2505Yc, C3639dU c3639dU, boolean z) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme));
        this.R = interfaceC0035Ai0;
        this.S = c1487Oh1;
        this.T = view;
        float f = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        Bg3.g(window, false);
        C8252uh1 c8252uh1 = new C8252uh1(getContext(), this.S.a, this.R, c2505Yc, c3639dU);
        c8252uh1.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c8252uh1.setClipChildren(false);
        c8252uh1.setElevation(gy.C(f));
        c8252uh1.setOutlineProvider(new YZ(1));
        this.U = c8252uh1;
        setContentView(c8252uh1);
        AbstractC8244uf3.d(c8252uh1, AbstractC8244uf3.a(view));
        AbstractC9048xf3.i(c8252uh1, AbstractC9048xf3.f(view));
        AbstractC8780wf3.c(c8252uh1, AbstractC8780wf3.b(view));
        g(this.R, this.S, enumC8144uI0);
        C1563Pa1 c1563Pa1 = new C1563Pa1(window.getDecorView());
        Cg3 c7662sV2 = Build.VERSION.SDK_INT >= 30 ? new C7662sV2(window, c1563Pa1) : new C7394rV2(window, c1563Pa1);
        boolean z2 = !z;
        c7662sV2.h(z2);
        c7662sV2.g(z2);
        U73.a(this.Q, this, new C8520vh1(this, 0));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void g(InterfaceC0035Ai0 interfaceC0035Ai0, C1487Oh1 c1487Oh1, EnumC8144uI0 enumC8144uI0) {
        this.R = interfaceC0035Ai0;
        this.S = c1487Oh1;
        c1487Oh1.getClass();
        ViewGroup.LayoutParams layoutParams = this.T.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i = 0;
        getWindow().setFlags(layoutParams2 != null && (layoutParams2.flags & 8192) != 0 ? 8192 : -8193, 8192);
        int iOrdinal = enumC8144uI0.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new C6288nN();
            }
            i = 1;
        }
        this.U.setLayoutDirection(i);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.R.a();
        }
        return zOnTouchEvent;
    }
}
