package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: renamed from: dH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3590dH2 extends AbstractC4710hU {
    public C5731lH2 R;
    public Context S;
    public EH2 T;
    public String U;
    public PowerManager.WakeLock V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ C5731lH2 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3590dH2(C5731lH2 c5731lH2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = c5731lH2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.d(null, null, 0L, null, null, this);
    }
}
