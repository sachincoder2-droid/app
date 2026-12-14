package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: n13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6195n13 implements InterfaceC7266r13, IInterface {
    public final IBinder a;

    public C6195n13(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
