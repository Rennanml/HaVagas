package br.edu.ifsp.scl.ads.prdm.sc3039005.havagas

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.ads.prdm.sc3039005.havagas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.celularCb.setOnCheckedChangeListener { _, isChecked ->
            binding.celularEt.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        binding.formacaoSp.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?, view: View?, position: Int, id: Long
            ) {
                binding.formacaoExtrasLl.removeAllViews()
                val selecionado = parent?.getItemAtPosition(position).toString()

                when (selecionado) {
                    "Fundamental", "Médio" -> {
                        addExtraField("Ano de formatura")
                    }
                    "Graduação", "Especialização" -> {
                        addExtraField("Ano de conclusão")
                        addExtraField("Instituição")
                    }
                    "Mestrado", "Doutorado" -> {
                        addExtraField("Ano de conclusão")
                        addExtraField("Instituição")
                        addExtraField("Título da monografia")
                        addExtraField("Orientador")
                    }
                }
                binding.formacaoExtrasLl.visibility = View.VISIBLE
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.salvarBtn.setOnClickListener { mostrarResumo() }
        binding.limparBtn.setOnClickListener { limparCampos() }
    }
    private fun addExtraField(hint: String) {
        val et = EditText(this)
        et.hint = hint
        et.layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = 8 }
        binding.formacaoExtrasLl.addView(et)
    }
    private fun MainActivity.mostrarResumo() {
        var resumo = "Nome: ${binding.nomeEt.text}\n" +
                "E-mail: ${binding.emailEt.text}" +
                if (binding.receberEmailCb.isChecked) " (receber e-mails)" else ""

        resumo += "\nTelefone: ${binding.telefoneEt.text}"

        if (binding.celularCb.isChecked) {
            resumo += "\nCelular: ${binding.celularEt.text}"
        }

        val telefoneTipo =
            findViewById<RadioButton>(binding.telefoneRg.checkedRadioButtonId)?.text
        if (telefoneTipo != null) resumo += "\nTipo de telefone: $telefoneTipo"

        val sexo = findViewById<RadioButton>(binding.sexoRg.checkedRadioButtonId)?.text
        if (sexo != null) resumo += "\nSexo: $sexo"

        resumo += "\nNascimento: ${binding.nascimentoDp.dayOfMonth}/" +
                "${binding.nascimentoDp.month + 1}/${binding.nascimentoDp.year}"

        resumo += "\nFormação: ${binding.formacaoSp.selectedItem}"

        // Captura campos extras
        for (i in 0 until binding.formacaoExtrasLl.childCount) {
            val et = binding.formacaoExtrasLl.getChildAt(i) as EditText
            resumo += "\n${et.hint}: ${et.text}"
        }

        resumo += "\nVagas de interesse: ${binding.vagasInteresseEt.text}"

        AlertDialog.Builder(this)
            .setTitle("Resumo do Cadastro")
            .setMessage(resumo)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun limparCampos() = with(binding) {
        nomeEt.text.clear()
        emailEt.text.clear()
        telefoneEt.text.clear()
        celularEt.text.clear()
        vagasInteresseEt.text.clear()
        receberEmailCb.isChecked = false
        celularCb.isChecked = false
        telefoneRg.clearCheck()
        sexoRg.check(R.id.masculino_rb)
        formacaoSp.setSelection(0)
        formacaoExtrasLl.removeAllViews()
        nascimentoDp.updateDate(2000, 0, 1)
    }
}


