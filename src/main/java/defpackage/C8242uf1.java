package defpackage;

import android.os.Build;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: uf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8242uf1 extends AbstractC6293nO0 implements InterfaceC5028if1 {
    public static final Method n0;
    public InterfaceC5028if1 m0;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                n0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // defpackage.InterfaceC5028if1
    public final void q(MenuC3957ef1 menuC3957ef1, MenuItemC5295jf1 menuItemC5295jf1) {
        InterfaceC5028if1 interfaceC5028if1 = this.m0;
        if (interfaceC5028if1 != null) {
            interfaceC5028if1.q(menuC3957ef1, menuItemC5295jf1);
        }
    }

    @Override // defpackage.InterfaceC5028if1
    public final void r(MenuC3957ef1 menuC3957ef1, MenuItemC5295jf1 menuItemC5295jf1) {
        InterfaceC5028if1 interfaceC5028if1 = this.m0;
        if (interfaceC5028if1 != null) {
            interfaceC5028if1.r(menuC3957ef1, menuItemC5295jf1);
        }
    }
}
