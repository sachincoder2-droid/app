package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: vL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC8426vL2 implements View.OnApplyWindowInsetsListener {
    public C7127qV2 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ InterfaceC7486rq1 c;

    public ViewOnApplyWindowInsetsListenerC8426vL2(View view, InterfaceC7486rq1 interfaceC7486rq1) {
        this.b = view;
        this.c = interfaceC7486rq1;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C7127qV2 c7127qV2C = C7127qV2.c(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        InterfaceC7486rq1 interfaceC7486rq1 = this.c;
        if (i < 30) {
            AbstractC8694wL2.a(windowInsets, this.b);
            if (c7127qV2C.equals(this.a)) {
                return ((ZA0) interfaceC7486rq1).a(view, c7127qV2C).b();
            }
        }
        this.a = c7127qV2C;
        C7127qV2 c7127qV2A = ((ZA0) interfaceC7486rq1).a(view, c7127qV2C);
        if (i >= 30) {
            return c7127qV2A.b();
        }
        Field field = EL2.a;
        AbstractC8158uL2.c(view);
        return c7127qV2A.b();
    }
}
