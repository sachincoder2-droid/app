package defpackage;

import android.speech.tts.TextToSpeech;

/* JADX INFO: loaded from: classes.dex */
public final class QD2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ TextToSpeech T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QD2(TextToSpeech textToSpeech, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = textToSpeech;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((QD2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        QD2 qd2 = new QD2(this.T, interfaceC4174fU);
        qd2.S = obj;
        return qd2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        TextToSpeech textToSpeech = this.T;
        Gg3.i(obj);
        try {
            new Integer(textToSpeech.stop());
        } catch (Throwable unused) {
        }
        try {
            textToSpeech.shutdown();
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
