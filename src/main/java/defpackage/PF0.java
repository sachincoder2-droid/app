package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class PF0 extends AbstractC2902ai1 implements OF0 {
    public InterfaceC0139Bi0 b0;
    public InterfaceC0139Bi0 c0;

    @Override // defpackage.OF0
    public final boolean Y(KeyEvent keyEvent) {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.b0;
        if (interfaceC0139Bi0 != null) {
            return ((Boolean) interfaceC0139Bi0.k(new C7596sF0(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.OF0
    public final boolean o(KeyEvent keyEvent) {
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.c0;
        if (interfaceC0139Bi0 != null) {
            return ((Boolean) interfaceC0139Bi0.k(new C7596sF0(keyEvent))).booleanValue();
        }
        return false;
    }
}
