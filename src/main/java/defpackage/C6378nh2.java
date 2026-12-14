package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* JADX INFO: renamed from: nh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6378nh2 extends AbstractC4710hU {
    public SocialAlarmReceiver R;
    public Context S;
    public Comparable T;
    public String U;
    public Object V;
    public String W;
    public C3973ei2 X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ SocialAlarmReceiver a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6378nh2(SocialAlarmReceiver socialAlarmReceiver, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.a0 = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return SocialAlarmReceiver.a(this.a0, null, null, null, 0, null, null, null, 0, this);
    }
}
