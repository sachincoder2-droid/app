package defpackage;

import com.getmaya.android.social.SocialAlarmReceiver;
import java.util.List;

/* JADX INFO: renamed from: vh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8521vh2 extends AbstractC4710hU {
    public C1696Qh2 R;
    public EnumC3647dW S;
    public List T;
    public List U;
    public C2240Vn2 V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ SocialAlarmReceiver Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8521vh2(SocialAlarmReceiver socialAlarmReceiver, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = socialAlarmReceiver;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return SocialAlarmReceiver.c(this.Z, null, null, null, 0, null, null, this);
    }
}
