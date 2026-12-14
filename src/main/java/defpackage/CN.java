package defpackage;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class CN extends Dialog implements InterfaceC6289nN0, InterfaceC0172Bq1, YX1 {
    public C6825pN0 O;
    public final C7416rb P;
    public final C0068Aq1 Q;

    public CN(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.P = new C7416rb(this);
        this.Q = new C0068Aq1(new Z9(this, 15));
    }

    public static void c(CN cn) {
        super.onBackPressed();
    }

    @Override // defpackage.InterfaceC0172Bq1
    public final C0068Aq1 a() {
        return this.Q;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.YX1
    public final U70 b() {
        return (U70) this.P.R;
    }

    public final C6825pN0 d() {
        C6825pN0 c6825pN0 = this.O;
        if (c6825pN0 != null) {
            return c6825pN0;
        }
        C6825pN0 c6825pN1 = new C6825pN0(this);
        this.O = c6825pN1;
        return c6825pN1;
    }

    public final void e() {
        AbstractC8244uf3.d(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        AbstractC8780wf3.c(getWindow().getDecorView(), this);
    }

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.Q.d();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C0068Aq1 c0068Aq1 = this.Q;
            c0068Aq1.e = onBackInvokedDispatcher;
            c0068Aq1.e(c0068Aq1.g);
        }
        this.P.w(bundle);
        d().d(EnumC3077bN0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        this.P.x(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().d(EnumC3077bN0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().d(EnumC3077bN0.ON_DESTROY);
        this.O = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.setContentView(view, layoutParams);
    }
}
