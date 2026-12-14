package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: renamed from: mW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6059mW2 extends AbstractC1386Ni0 implements InterfaceC0867Ii0 {
    public static final C6059mW2 W = new C6059mW2(6, AbstractC6327nW2.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.InterfaceC0867Ii0
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        QQ qq = (QQ) obj2;
        C6595oW2 c6595oW2 = (C6595oW2) obj3;
        C8693wL1 c8693wL1 = (C8693wL1) obj6;
        int i = FZ1.a;
        C7491rr2 c7491rr2 = new C7491rr2(context, (WorkDatabase) obj4, qq);
        AbstractC1655Px1.a(context, SystemJobService.class, true);
        Ki3.w().getClass();
        return AbstractC6820pM.i(c7491rr2, new C2130Um0(context, qq, (TD2) obj5, c8693wL1, new YJ1(20, c8693wL1, c6595oW2), c6595oW2));
    }
}
