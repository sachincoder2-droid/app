package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.io.Serializable;

/* JADX INFO: renamed from: Bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0194Bw extends AbstractC4710hU {
    public C0402Dw R;
    public Context S;
    public Object T;
    public Object U;
    public Serializable V;
    public AudioManager W;
    public String X;
    public long Y;
    public long Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ C0402Dw b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0194Bw(C0402Dw c0402Dw, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.b0 = c0402Dw;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.l(null, null, false, 0L, null, null, this);
    }
}
