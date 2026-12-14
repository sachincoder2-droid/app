package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* JADX INFO: renamed from: oh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6646oh2 extends AbstractC4710hU {
    public Context R;
    public String S;
    public /* synthetic */ Object T;
    public final /* synthetic */ SocialAlarmReceiver U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6646oh2(SocialAlarmReceiver socialAlarmReceiver, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        C3639dU c3639dU = SocialAlarmReceiver.a;
        return this.U.e(this, null, null);
    }
}
