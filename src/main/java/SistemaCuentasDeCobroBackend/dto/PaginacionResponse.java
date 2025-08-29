package SistemaCuentasDeCobroBackend.dto;

import java.util.List;

public class PaginacionResponse<T> {
    private List<T> content;   // lista de resultados
    private long totalElements; // total de registros
    private int totalPages;     // total de páginas
    private int page;           // página actual
    private int size;           // tamaño de página

    public PaginacionResponse(List<T> content, long totalElements, int totalPages, int page, int size) {
        this.content = content;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.page = page;
        this.size = size;
    }

    // Getters & Setters
    public List<T> getContent() { return content; }
    public void setContent(List<T> content) { this.content = content; }

    public long getTotalElements() { return totalElements; }
    public void setTotalElements(long totalElements) { this.totalElements = totalElements; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}
