package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: Qk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1707Qk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ AbstractC6978px0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC2232Vl2 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707Qk1(Context context, AbstractC6978px0 abstractC6978px0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context2, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = abstractC6978px0;
        this.W = interfaceC0035Ai0;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = context2;
        this.b0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1707Qk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        C1707Qk1 c1707Qk1 = new C1707Qk1(this.U, this.V, this.W, this.X, (InterfaceC6123mk1) this.Y, interfaceC6123mk1, this.a0, this.b0, interfaceC4174fU);
        c1707Qk1.T = obj;
        return c1707Qk1;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007c A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x001e, all -> 0x00b0, blocks: (B:7:0x0018, B:27:0x0073, B:30:0x007c, B:33:0x008a, B:38:0x00b6, B:40:0x00bb, B:37:0x00b1, B:14:0x002d, B:20:0x0057, B:24:0x005f, B:17:0x003c, B:34:0x00a3), top: B:47:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x001e, all -> 0x00b0, blocks: (B:7:0x0018, B:27:0x0073, B:30:0x007c, B:33:0x008a, B:38:0x00b6, B:40:0x00bb, B:37:0x00b1, B:14:0x002d, B:20:0x0057, B:24:0x005f, B:17:0x003c, B:34:0x00a3), top: B:47:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {all -> 0x001e, all -> 0x00b0, blocks: (B:7:0x0018, B:27:0x0073, B:30:0x007c, B:33:0x008a, B:38:0x00b6, B:40:0x00bb, B:37:0x00b1, B:14:0x002d, B:20:0x0057, B:24:0x005f, B:17:0x003c, B:34:0x00a3), top: B:47:0x000e }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Object objE;
        Object objH;
        Uri uri;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        Object obj2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk2 = this.b0;
        try {
            if (i != 0) {
                if (i == 1) {
                    WU wu2 = (WU) this.T;
                    Gg3.i(obj);
                    wu = wu2;
                    objE = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    objH = obj;
                }
                uri = (Uri) objH;
                interfaceC6123mk1 = this.Z;
                if (uri == null) {
                    Integer num = new Integer(R.string.toolsui_images_share_failed);
                    DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                    interfaceC6123mk1.setValue(num);
                    AbstractC2331Wk1.f(interfaceC6123mk2, false);
                    return obj2;
                }
                this.a0.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("image/jpeg").putExtra("android.intent.extra.STREAM", uri).addFlags(1), null).addFlags(1));
                nu1 = obj2;
                if (!(!(nu1 instanceof NU1))) {
                    Integer num2 = new Integer(R.string.toolsui_images_share_failed);
                    DateTimeFormatter dateTimeFormatter2 = AbstractC2331Wk1.a;
                    interfaceC6123mk1.setValue(num2);
                }
                return obj2;
            }
            Gg3.i(obj);
            wu = (WU) this.T;
            Context context = this.U;
            AbstractC6978px0 abstractC6978px0 = this.V;
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.W;
            InterfaceC6123mk1 interfaceC6123mk3 = this.X;
            InterfaceC2232Vl2 interfaceC2232Vl2 = this.Y;
            InterfaceC6123mk1 interfaceC6123mk4 = this.Z;
            this.T = wu;
            this.S = 1;
            objE = AbstractC2331Wk1.e(context, abstractC6978px0, interfaceC0035Ai0, interfaceC6123mk3, (InterfaceC6123mk1) interfaceC2232Vl2, interfaceC6123mk4, this);
            if (objE == xu) {
                return xu;
            }
            String str = (String) objE;
            if (str == null) {
                AbstractC2331Wk1.f(interfaceC6123mk2, false);
                return obj2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1603Pk1 c1603Pk1 = new C1603Pk1(null, this.U, str);
            this.T = wu;
            this.S = 2;
            objH = AbstractC5030if3.h(executorC8203uX, c1603Pk1, this);
            if (objH == xu) {
                return xu;
            }
            uri = (Uri) objH;
            interfaceC6123mk1 = this.Z;
            if (uri == null) {
                Integer num3 = new Integer(R.string.toolsui_images_share_failed);
                DateTimeFormatter dateTimeFormatter3 = AbstractC2331Wk1.a;
                interfaceC6123mk1.setValue(num3);
                AbstractC2331Wk1.f(interfaceC6123mk2, false);
                return obj2;
            }
            this.a0.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("image/jpeg").putExtra("android.intent.extra.STREAM", uri).addFlags(1), null).addFlags(1));
            nu1 = obj2;
            if (!(!(nu1 instanceof NU1))) {
                Integer num4 = new Integer(R.string.toolsui_images_share_failed);
                DateTimeFormatter dateTimeFormatter4 = AbstractC2331Wk1.a;
                interfaceC6123mk1.setValue(num4);
            }
            return obj2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        } finally {
            AbstractC2331Wk1.f(interfaceC6123mk2, false);
        }
    }
}
