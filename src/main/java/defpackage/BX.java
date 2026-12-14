package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class BX implements AZ1 {
    public static final Logger f = Logger.getLogger(ZE2.class.getName());
    public final YD0 a;
    public final Executor b;
    public final C2207Vf1 c;
    public final Q70 d;
    public final InterfaceC2252Vq2 e;

    public BX(Executor executor, C2207Vf1 c2207Vf1, YD0 yd0, Q70 q70, InterfaceC2252Vq2 interfaceC2252Vq2) {
        this.b = executor;
        this.c = c2207Vf1;
        this.a = yd0;
        this.d = q70;
        this.e = interfaceC2252Vq2;
    }
}
