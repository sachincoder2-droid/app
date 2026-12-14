package defpackage;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class HT implements InterfaceC2389Wz {
    public final Object a;
    public volatile Object b;

    public HT() {
        this.a = new CopyOnWriteArraySet();
    }

    @Override // defpackage.InterfaceC2389Wz
    public InterfaceC7011q40 create(int i) {
        if (((String) this.b) != null) {
            return null;
        }
        try {
            return new F30(H30.h((Context) this.a));
        } catch (Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            this.b = AbstractC5868ln2.p0(160, AbstractC5868ln2.s0("dtln " + simpleName + ": " + message).toString());
            return null;
        }
    }

    @Override // defpackage.InterfaceC2389Wz
    public String getEngine() {
        return "dtln128";
    }

    @Override // defpackage.InterfaceC2389Wz
    public String getUnavailable() {
        return (String) this.b;
    }

    public HT(Context context) {
        this.a = context.getApplicationContext();
    }
}
