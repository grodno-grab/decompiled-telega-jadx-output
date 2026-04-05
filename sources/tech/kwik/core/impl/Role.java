package tech.kwik.core.impl;

/* JADX INFO: loaded from: classes5.dex */
public enum Role {
    Client,
    Server;

    public Role other() {
        Role role = Client;
        return this == role ? Server : role;
    }
}
