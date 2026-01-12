package com.br.samu.sudoko.domain;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetOfNine {

    private final List<UniqueField> fields;


    public SetOfNine(List<UniqueField> fields) {
        if (fields.size() != 9) {
            throw new IllegalArgumentException("A sequencia deve ter extamente 9 campos");
        }
        this.fields = List.copyOf(fields);
    }

    public List<UniqueField> getFields() {
        return fields;
    }

    public boolean isValid() {
        Set<Integer> seen = new HashSet<>();
        for (UniqueField field : fields) {
            if (!field.isEpty()) {
                if (!seen.add(field.getNumber())) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isComplete() {
        return fields.stream().noneMatch(UniqueField::isEpty);
    }
}
