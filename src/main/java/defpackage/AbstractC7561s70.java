package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: s70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7561s70 {
    public static final List a = AbstractC6820pM.i("message", "msg", "text", "body", "content", "subject", "caption", "script", "code", "prompt", "note", "comment", "reply", "answer", "password", "pin", "otp", "token", "key", "secret", "credential");
    public static final List b = AbstractC6820pM.i("contact", "recipient", "target", "chat", "group", "package", "activity", "query", "search", "topic", "title", "symbol", "ticker", "stock", "exchange", "domain", "site", "device", "room", "entity", "index", "position", "language", "voice", "persona", "style", "duration", "minute", "second", "hour", "count", "limit");
    public static final Set c = B52.i("id", "to", "name", "number", "app", "url", "slot", "kind", "type", "mode", "action", "state", "level", "value", "date", "time", "when", "days");

    public static String a(String str, LinkedHashMap linkedHashMap) {
        if (linkedHashMap.isEmpty()) {
            return str.concat("()");
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(linkedHashMap.entrySet(), 6), ", ", null, null, C5120j10.j0, 30);
        int size = linkedHashMap.size() - 6;
        return AbstractC1258Mc0.k(str, "(", strQ, size > 0 ? AbstractC1329Mu.g(", +", size, " more") : "", ")");
    }
}
