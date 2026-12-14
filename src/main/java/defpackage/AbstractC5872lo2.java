package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5872lo2 {
    public static final List a = AbstractC6820pM.i("thank you", "thanks for", "thankyou", "success", "successful", "successfully", "submitted", "has been received", "we have received", "received your", "confirmed", "is confirmed", "confirmation number", "booking id", "order id", "order number", "order placed", "order has been placed", "booking confirmed", "payment successful", "payment received", "registration successful", "registered successfully", "application submitted", "message sent", "sent successfully", "we will get back", "we'll get back", "we will contact", "shukriya", "dhanyavaad", "dhanyawad", "safal", "धन्यवाद", "सफल", "सफलतापूर्वक", "प्राप्त");
    public static final List b = AbstractC6820pM.i("error", "failed", "failure", "unsuccessful", "invalid", "incorrect", "try again", "went wrong", "not valid", "is required", "required field", "this field is required", "please enter", "please fill", "please select", "declined", "denied", "could not", "couldn't", "unable to", "galat", "asafal", "त्रुटि", "असफल", "विफल", "गलत");
    public static final LQ1 c = new LQ1("[\\n.!?\\u0964]+");

    public static String a(String str, String str2) {
        Object next;
        List listH = c.h(0, str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!AbstractC6642og3.e(AbstractC6642og3.g((String) next), str2));
        String str3 = (String) next;
        if (str3 == null) {
            return str2;
        }
        return str3.length() <= 160 ? str3 : AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(160, str3)).toString(), "...");
    }
}
